package view;

import javafx.scene.control.*;

public class Styles {

    public static void styleTextField(TextField tf) {
        tf.setStyle("-fx-padding:12; -fx-font-size:14px;");
        tf.setMaxWidth(Double.MAX_VALUE);
    }

    public static void stylePasswordField(PasswordField pf) {
        pf.setStyle("-fx-padding:12; -fx-font-size:14px;");
        pf.setMaxWidth(Double.MAX_VALUE);
    }

    public static void styleButton(Button btn) {
        btn.setStyle("-fx-background-color:#c0392b; -fx-text-fill:white; -fx-padding:12; -fx-font-size:14px;");
        btn.setMaxWidth(Double.MAX_VALUE);
    }

    public static void styleSidebar(Button btn) {
        btn.setStyle("-fx-background-color:transparent; -fx-padding:10; -fx-font-size:14px;");
        btn.setMaxWidth(Double.MAX_VALUE);
    }
}