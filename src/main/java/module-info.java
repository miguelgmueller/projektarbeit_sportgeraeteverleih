module ims.sargans {
    requires javafx.controls;
    requires javafx.fxml;

    opens ims.sargans to javafx.fxml;
    exports ims.sargans;
}
