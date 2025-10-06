package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class Board extends JPanel {

    private final int BOARD_WIDTH = 10;   // columnas típicas del Tetris
    private final int BOARD_HEIGHT = 20;  // filas típicas del Tetris
    private final int CELL_SIZE = 30;     // tamaño celda (más grande para verlo mejor)

    public Board() {
        setPreferredSize(new Dimension(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // --- Dibujar grilla del tablero ---
        g2d.setColor(Color.DARK_GRAY);
        for (int x = 0; x < BOARD_WIDTH; x++) {
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                g2d.drawRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }

        // --- Dibujar la base en forma de balanza ---
        drawBalanzaBase(g2d);
    }

    private void drawBalanzaBase(Graphics2D g2d) {
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // Parte superior de la base (altura donde se apoyan las piezas)
        int baseY = panelHeight - CELL_SIZE * 2;  // “piso” curvo
        int bottom = panelHeight;                 // borde inferior

        // Dibujar base curva tipo balanza
        Path2D.Double path = new Path2D.Double();
        path.moveTo(CELL_SIZE, baseY);

        // Curva cóncava hacia arriba (como una balanza)
        path.curveTo(
                panelWidth * 0.25, baseY + 40,
                panelWidth * 0.75, baseY + 40,
                panelWidth - CELL_SIZE, baseY
        );

        // Cerrar por abajo para rellenar
        path.lineTo(panelWidth - CELL_SIZE, bottom);
        path.lineTo(CELL_SIZE, bottom);
        path.closePath();

        // Relleno y borde
        g2d.setColor(new Color(200, 30, 30)); // rojo balanza
        g2d.fill(path);
        g2d.setColor(Color.WHITE);
        g2d.draw(path);
    }
}
