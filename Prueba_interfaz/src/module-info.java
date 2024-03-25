module Prueba_interfaz {
	requires javafx.controls;
	requires javafx.fxml;
	
	opens application to javafx.graphics, javafx.fxml;
	opens resources to javafx.fxml;
	
	exports resources;
}
