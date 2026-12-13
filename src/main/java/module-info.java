module cl.duoc.levelup {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.levelup to javafx.fxml;
    exports cl.duoc.levelup;
    exports cl.duoc.levelup.controller;
    opens cl.duoc.levelup.controller to javafx.fxml;

    exports cl.duoc.levelup.model;
    opens cl.duoc.levelup.model to javafx.base;
}