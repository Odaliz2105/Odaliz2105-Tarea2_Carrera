package carrera;

import hilos.Personaje;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class ControladorCarrera {

    @FXML private ImageView imgPerson1;
    @FXML private ImageView imgPerson2;
    @FXML private ImageView imgPerson3;
    @FXML private Button btnIniciar;
    @FXML private Label lblGanador;

    @FXML
    public void iniciarCarrera() {

        // Reiniciar posiciones
        imgPerson1.setLayoutX(33);
        imgPerson2.setLayoutX(33);
        imgPerson3.setLayoutX(33);

        lblGanador.setText("Ganador: ");

        // Crear hilos
        Personaje p1 = new Personaje(imgPerson1, lblGanador, "Mickey");
        Personaje p2 = new Personaje(imgPerson2, lblGanador, "Donald");
        Personaje p3 = new Personaje(imgPerson3, lblGanador, "Goofy");

        // Iniciar carrera
        p1.start();
        p2.start();
        p3.start();
    }
}