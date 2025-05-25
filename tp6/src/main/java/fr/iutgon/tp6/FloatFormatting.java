package fr.iutgon.tp6;

import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;
import javafx.scene.text.TextAlignment;

import java.text.NumberFormat;
import java.util.Locale;

public class FloatFormatting<T> extends TableCell<T, Number> {

    @Override
    public void updateItem(Number item, boolean empty) {
        super.updateItem(item, empty);
        setAlignment(Pos.CENTER_RIGHT);
        PseudoClass negatifCSS = PseudoClass.getPseudoClass("negatif");
        if (empty || item == null) {
            setGraphic(null);
            setText(null);
            pseudoClassStateChanged(negatifCSS, false);
        } else {
            setText(NumberFormat.getCurrencyInstance(Locale.FRANCE).format(item));
            if (item.floatValue() < 0f) pseudoClassStateChanged(negatifCSS, true);
            else pseudoClassStateChanged(negatifCSS, false);
        }
    }
}
