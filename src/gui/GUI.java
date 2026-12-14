package gui;

import javax.swing.*;
import java.awt.*;
import solver.Solver;
import solver.SudokuSolver;


public class GUI {
    private SudokuSolver solver;
    private JTextField[][] board = new JTextField[9][9];

    public GUI(SudokuSolver solver) {
        this.solver = solver;
        SwingUtilities.invokeLater(() -> createWindow("Sudoku Solver"));
    }

    private void createWindow(String title) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container pane = frame.getContentPane();


        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new GUI(new Solver());
    }
}

