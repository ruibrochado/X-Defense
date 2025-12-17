package gui;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.Position;
import viewer.Color;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * controla todos butões, deteta quando são ativados e dá run no onClick dos mesmos
 */
public class ButtonManager {
    private List<Button> buttons = new ArrayList<>(); // lista de todos os botões
    private Position placementPosition = null; // posição em que queremos colocar a torre
    private Button activeButton = null; // se != null guarda a informação do botão que vai ser usado no próximo click


    public void addButton(Button button) {
        buttons.add(button);
    }

    /**
     * ativar os onClicks
     */
    public void handleMouseClick(Position clickPos) {
        // se estivermos no modo de "Placement", sair do mesmo
        if (placementPosition != null) {
            return;
        }

        // verificar se o click foi num botão
        for (Button button : buttons) {
            if (button.contains(clickPos)) {
                // desativa o botão anterior
                if (activeButton != null) {
                    activeButton.setActive(false);
                }
                // ativa o novo botão
                button.setActive(true);
                activeButton = button;
                button.click();
                return;
            }
        }
        if (activeButton != null) {
            activeButton.setActive(false);
            activeButton = null;
        }
    }

    public Position getAndClearPlacementPosition() {
        Position position = placementPosition;
        placementPosition = null; // limpa a posição
        if (activeButton != null) {
            activeButton.setActive(false); // desativa o botão
            activeButton = null;
        }
        return position;
    }

    public boolean hasPlacementPosition() {
        return placementPosition != null;
    }

    /**
     * draw a todos os botões
     */
    public void drawButtons(GUI gui) throws IOException {
        for (Button button : buttons) {
            button.draw(gui);
        }
    }
}