package com.aor.towerdefense.gui.widgets;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * controla todos butões, deteta quando são ativados e dá run no onClick dos mesmos
 */
public class ButtonManager {
    private final List<Button> buttons = new ArrayList<>(); // lista de todos os botões
    private Button activeButton = null; // se != null guarda a informação do botão que vai ser usado no próximo click

    public void addButton(Button button) {
        buttons.add(button);
    }

    /**
     * ativar os onClicks
     */
    public void handleMouseClick(Position clickPos) {
        // verificar se o click foi num botão
        for (Button button : buttons) {
            if (button.contains(clickPos)) {
                // desativa o botão anterior
                if (activeButton != null && activeButton != button) {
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

    /**
     * draw a todos os botões
     */
    public void drawButtons(GUI gui) throws IOException {
        for (Button button : buttons) {
            button.draw(gui);
        }
    }
}