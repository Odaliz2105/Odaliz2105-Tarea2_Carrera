package hilos;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.util.Random;

public class Personaje extends Thread {

    private ImageView personaje;
    private Label lblGanador;
    private String nombre;
    private Random random = new Random();

    public Personaje(ImageView personaje, Label lblGanador, String nombre) {
        this.personaje = personaje;
        this.lblGanador = lblGanador;
        this.nombre = nombre;
    }

    @Override
    public void run() {

        while (personaje.getLayoutX() < 500) {

            int avance = random.nextInt(9) + 2;
            int pausa = random.nextInt(100) + 50;

            Platform.runLater(() ->
                    personaje.setLayoutX(personaje.getLayoutX() + avance)
            );

            try {
                Thread.sleep(pausa);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Platform.runLater(() -> {
            if (lblGanador.getText().equals("Ganador: ")) {
                lblGanador.setText("Ganador: " + nombre);
            }
        });
    }
}