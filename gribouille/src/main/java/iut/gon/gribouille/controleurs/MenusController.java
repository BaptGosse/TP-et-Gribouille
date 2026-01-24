package iut.gon.gribouille.controleurs;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.stage.FileChooser;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import javafx.scene.image.PixelReader;
import javafx.scene.paint.Color;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

import java.net.URL;
import java.util.ResourceBundle;

public class MenusController implements Initializable {

    @FXML
    public ToggleGroup outils;

    @FXML
    public ToggleGroup epaisseur;
    @FXML
    public RadioMenuItem starsmash;
    @FXML
    public RadioMenuItem pencil;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        outils.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
           if(newValue != null){
               RadioMenuItem o = (RadioMenuItem) newValue;
               if(o.equals(pencil)){
                   controleur.onCrayon();
               }
               else if(o.equals(starsmash)){
                   controleur.onEtoile();
               }
           }
        });

        epaisseur.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue != null){
                RadioMenuItem e = (RadioMenuItem) newValue;
                controleur.epaisseur.set(Integer.parseInt(e.getText()));
            }
        });
    }

    @FXML
    public void onQuitte() {
        if(controleur.onQuitter()){
            Platform.exit();
        }
    }

    @FXML
    public void onAPropos() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("À propos de Gribouille");
        alert.setHeaderText("Gribouille - Application de dessin");
        alert.setContentText("Application de dessin développée en JavaFX\n" +
                "Université de Caen Normandie\n" +
                "BUT Informatique - Année 1\n\n" +
                "Fonctionnalités :\n" +
                "• Outils : Crayon et Étoile\n" +
                "• Sélection de couleurs\n" +
                "• Contrôle d'épaisseur\n" +
                "• Sauvegarde et chargement de dessins\n" +
                "• Export en image PNG");
        alert.showAndWait();
    }

    @FXML
    public void onCharger() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Charger un dessin");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichiers Gribouille", "*.grib"));
        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                @SuppressWarnings("unchecked")
                List<iut.gon.gribouille.modele.Figure> figures =
                        (List<iut.gon.gribouille.modele.Figure>) ois.readObject();
                controleur.dessin.setFigures(figures);
                controleur.dessin.setNomDuFichier(file.getName());
                controleur.dessin.setEstModifie(false);

                controleur.dessinController.efface();
                for (var figure : figures) {
                    if (figure instanceof iut.gon.gribouille.modele.Trace) {
                        for (int i = 0; i < figure.getPoints().size() - 1; i++) {
                            controleur.dessinController.trace(
                                    figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY(),
                                    figure.getPoints().get(i + 1).getX(), figure.getPoints().get(i + 1).getY(),
                                    figure.getCouleur(), figure.getEpaisseur());
                        }
                    } else if (figure instanceof iut.gon.gribouille.modele.Etoile) {
                        for (var point : figure.getPoints()) {
                            controleur.dessinController.trace(
                                    ((iut.gon.gribouille.modele.Etoile) figure).getCentre().getX(),
                                    ((iut.gon.gribouille.modele.Etoile) figure).getCentre().getY(),
                                    point.getX(), point.getY(),
                                    figure.getCouleur(), figure.getEpaisseur());
                        }
                    }
                }
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setHeaderText("Erreur lors du chargement");
                alert.setContentText("Impossible de charger le fichier : " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    public void onSauvegarder() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sauvegarder le dessin");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichiers Gribouille", "*.grib"));

        if (!controleur.dessin.getNomDuFichier().equals("Sans Nom")) {
            fileChooser.setInitialFileName(controleur.dessin.getNomDuFichier());
        }

        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(controleur.dessin.getFigures());
                controleur.dessin.setNomDuFichier(file.getName());
                controleur.dessin.setEstModifie(false);
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setHeaderText("Erreur lors de la sauvegarde");
                alert.setContentText("Impossible de sauvegarder le fichier : " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    public void onExporter() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Exporter le dessin");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images PNG", "*.png"));
        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try {
                WritableImage image = controleur.dessinController.grib_grid_canvas.snapshot(new SnapshotParameters(), null);
                savePNG(image, file);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Export réussi");
                alert.setHeaderText(null);
                alert.setContentText("Le dessin a été exporté avec succès !");
                alert.showAndWait();
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setHeaderText("Erreur lors de l'export");
                alert.setContentText("Impossible d'exporter le fichier : " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    private void savePNG(WritableImage image, File file) throws IOException {
        int width = (int) image.getWidth();
        int height = (int) image.getHeight();
        PixelReader reader = image.getPixelReader();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(baos);

        // En-tête PNG
        dos.write(new byte[]{(byte)137, 80, 78, 71, 13, 10, 26, 10});

        // Chunk IHDR
        writeChunk(dos, "IHDR", createIHDR(width, height));

        // Chunk IDAT (données image)
        writeChunk(dos, "IDAT", createIDAT(reader, width, height));

        // Chunk IEND
        writeChunk(dos, "IEND", new byte[0]);

        Files.write(file.toPath(), baos.toByteArray());
    }

    private byte[] createIHDR(int width, int height) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(baos);
        dos.writeInt(width);
        dos.writeInt(height);
        dos.writeByte(8);  // Bit depth
        dos.writeByte(6);  // Color type: RGBA
        dos.writeByte(0);  // Compression
        dos.writeByte(0);  // Filter
        dos.writeByte(0);  // Interlace
        return baos.toByteArray();
    }

    private byte[] createIDAT(PixelReader reader, int width, int height) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        for (int y = 0; y < height; y++) {
            baos.write(0); // Filter type: None
            for (int x = 0; x < width; x++) {
                Color color = reader.getColor(x, y);
                baos.write((int)(color.getRed() * 255));
                baos.write((int)(color.getGreen() * 255));
                baos.write((int)(color.getBlue() * 255));
                baos.write((int)(color.getOpacity() * 255));
            }
        }

        // Compression avec Deflater
        Deflater deflater = new Deflater();
        deflater.setInput(baos.toByteArray());
        deflater.finish();

        ByteArrayOutputStream compressed = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (!deflater.finished()) {
            int count = deflater.deflate(buffer);
            compressed.write(buffer, 0, count);
        }
        deflater.end();

        return compressed.toByteArray();
    }

    private void writeChunk(DataOutputStream dos, String type, byte[] data) throws IOException {
        dos.writeInt(data.length);
        dos.writeBytes(type);
        dos.write(data);

        CRC32 crc = new CRC32();
        crc.update(type.getBytes());
        crc.update(data);
        dos.writeInt((int)crc.getValue());
    }
}
