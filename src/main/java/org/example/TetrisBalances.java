package org.example;

import javax.swing.*;


public class TetrisBalances extends JFrame {
// Constructor de la clase TetrisBalances
    public TetrisBalances() {
        setTitle("Tetris");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Board board = new Board();
        add(board);

        pack(); // ajusta al tamaño del JPanel
        setLocationRelativeTo(null); // centrar en pantalla
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TetrisBalances ventana = new TetrisBalances(); // ✅ acá se crea la instancia
            ventana.setVisible(true);                      // ✅ usamos 'ventana', no 'game'
        });
    }
}
