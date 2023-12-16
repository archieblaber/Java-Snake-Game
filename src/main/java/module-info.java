module Coursework {
    opens MVC.Models;
    opens MVC.Controllers;
    opens MVC.Views to javafx.fxml;

    requires java.desktop;
    requires jlayer;
    requires javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;

    exports MVC;
    exports MVC.Models;
    exports MVC.Controllers;
    exports MVC.Views;
    opens MVC to javafx.fxml;

}