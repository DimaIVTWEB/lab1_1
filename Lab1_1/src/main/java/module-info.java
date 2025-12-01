module io.jfxdevelop.lab1_1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens io.jfxdevelop.lab1_1 to javafx.fxml;
    exports io.jfxdevelop.lab1_1;
}