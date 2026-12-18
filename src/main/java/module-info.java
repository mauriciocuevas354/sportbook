module cl.dsy1102.sportbook {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.dsy1102.sportbook to javafx.fxml;
    opens cl.dsy1102.sportbook.controller to javafx.fxml;
    opens cl.dsy1102.sportbook.model to javafx.base;
    exports cl.dsy1102.sportbook;
    exports cl.dsy1102.sportbook.model;
    exports cl.dsy1102.sportbook.controller;
    exports cl.dsy1102.sportbook.database;
    exports cl.dsy1102.sportbook.dao;
}