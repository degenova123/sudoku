package gui;

import javax.swing.*;
import java.awt.*;
import solver.Solver;
import solver.SudokuSolver;

public class GUI {
    private SudokuSolver solver;
    private JTextField[][] board = new JTextField[9][9];
    private JLabel operationsLabel = new JLabel();

    public GUI(SudokuSolver solver) {
        this.solver = solver;
        SwingUtilities.invokeLater(() -> createWindow("Sudoku Solver"));
    }

    private void createWindow(String title) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container pane = frame.getContentPane();

        JPanel grid = new JPanel(new GridLayout(9, 9));
        grid.setPreferredSize(new Dimension(450, 400));
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                JTextField field = new JTextField();
                field.setFont(new Font("SansSerif", Font.BOLD, 20));
                field.setHorizontalAlignment(JTextField.CENTER);

                if (((r / 3) + (c / 3)) % 2 == 0) {
                    field.setBackground(new Color(255, 130, 0));
                } else {
                    field.setBackground(Color.WHITE);
                }

                board[r][c] = field;
                grid.add(field);
            }
        }
        pane.add(grid, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton solveButton = new JButton("Solve");
        solveButton.addActionListener(e -> solve());
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearAll());
        buttons.add(solveButton);
        buttons.add(clearButton);
        buttons.add(operationsLabel);
        pane.add(buttons, BorderLayout.SOUTH);

        renderOperations();

        frame.pack();
        frame.setVisible(true);
    }

    private void solve() {
        solver.clearAll();
        try {
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    String text = board[r][c].getText().trim();
                    if (!text.isEmpty()) {
                        try {
                            int digit = Integer.parseInt(text);
                            if (digit == 0) {
                                throw new IllegalArgumentException("Invalid digit");
                            }
                            solver.set(r, c, digit);
                        } catch (Exception e) {
                            // show invalid
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid input in cell (" + (r + 1) + ", " + (c + 1) + ")",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            throw e;
                        }
                    }
                }
            }
            boolean result = solver.solve();
            if (!result) {
                // show invalid
                JOptionPane.showMessageDialog(
                        null,
                        "No valid solution to sudoku",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                throw new Error("No valid solution");
            }

            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    board[r][c].setText(Integer.toString(solver.get(r, c)));
                }
            }
            renderOperations();
        } catch (Error error) {
            System.err.println(error);
        }
    }

    private void clearAll() {
        solver.clearAll();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                board[r][c].setText("");
            }
        }
        renderOperations();
    }

    private void renderOperations() {
        operationsLabel.setText(solver.getOperations() + " operations");
    }

    public static void main(String[] args) {
        new GUI(new Solver());
    }
}
