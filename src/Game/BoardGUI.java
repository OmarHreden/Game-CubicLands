package Game;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
public class BoardGUI {
    private JFrame frame;
    private Board board;
    private JPanel boardPanel;
    private List<Color> availableColors = new ArrayList<>(
            List.of(Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW)
    );
    public BoardGUI() {
        frame = new JFrame("Cubic Lands - Board Editor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);
        frame.setLayout(new BorderLayout());

        setupInputPanel();

        frame.setVisible(true);
    }


    private void setupInputPanel() {
        JPanel inputPanel = new JPanel();

        JLabel rowsLabel = new JLabel("Rows:");
        JTextField rowsField = new JTextField(3);

        JLabel colsLabel = new JLabel("Cols:");
        JTextField colsField = new JTextField(3);

        JButton createButton = new JButton("Create Board");
        JButton loadButton = new JButton("Load Level");

        loadButton.addActionListener(e -> {
            Board loadedBoard = LevelGame.loadLevel("level1.txt");
            if (loadedBoard != null) {
                this.board = loadedBoard;
                drawBoard();
            } else {
                JOptionPane.showMessageDialog(frame, "");
            }
        });

        createButton.addActionListener(e -> {
            try {
                int rows = Integer.parseInt(rowsField.getText());
                int cols = Integer.parseInt(colsField.getText());
                board = new Board(rows, cols);
                drawBoard();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "");
            }
        });

        inputPanel.add(rowsLabel);
        inputPanel.add(rowsField);
        inputPanel.add(colsLabel);
        inputPanel.add(colsField);
        inputPanel.add(createButton);
        inputPanel.add(loadButton);

        frame.add(inputPanel, BorderLayout.NORTH);
    }



    private void drawBoard() {
        if (boardPanel != null) frame.remove(boardPanel);
        int rows = board.getRows();
        int cols = board.getCols();
        boardPanel = new JPanel(new GridLayout(rows, cols));

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton cellButton = new JButton();
                Board.Cell cell = board.getCell(i, j);

                cellButton.setBackground(cell.getColor());
                if (cell.getType().equals("player"))
                cellButton.setText("P");
                else if (cell.getType().equals("justone")) {
                    cellButton.setText("X");

                }

                cellButton.setOpaque(true);
                cellButton.setBorderPainted(true);

                int row = i;
                int col = j;


                cellButton.addActionListener(e -> showCellDialog(row, col, cellButton));

                boardPanel.add(cellButton);
            }
        }

        frame.add(boardPanel, BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
    }

    private void showCellDialog(int row, int col, JButton button) {
        String[] options = {" player", " color", "justone", "null","nothing","print","print type"};
        int choice = JOptionPane.showOptionDialog(
                frame,
                "select " + row + "," + col + "):",
                "chosis",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {
            case 0 -> {
                if (board.Existplayer() !=true) {
                    String[] colors = {"Red", "Green", "Yellow", "Blue"};
                    String selectedColor = (String) JOptionPane.showInputDialog(
                            frame,
                            " selected color player",
                            "Player Color",
                            JOptionPane.PLAIN_MESSAGE,
                            null,
                            colors,
                            colors[0]
                    );

                    if (selectedColor != null) {
                        Color playerColor = switch (selectedColor) {
                            case "Red" -> Color.RED;
                            case "Green" -> Color.GREEN;
                            case "Yellow" -> Color.YELLOW;
                            case "Blue" -> Color.BLUE;
                            default -> Color.WHITE;
                        };


                        board.addPlayer(row, col, playerColor);
                        button.setText("P");
                        button.setForeground(Color.BLACK);
                        button.setBackground(playerColor);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "player already existed");
                }}
            case 1 -> {
                if (availableColors.isEmpty()) {
                JOptionPane.showMessageDialog(null, "");
                return;
            }

                String[] colorNames = availableColors.stream().map(c -> {
                    if (c.equals(Color.RED)) return "Red";
                    if (c.equals(Color.GREEN)) return "Green";
                    if (c.equals(Color.BLUE)) return "Blue";
                    if (c.equals(Color.YELLOW)) return "yellow";
                    return " ";
                }).toArray(String[]::new);

                String selectedColorName = (String) JOptionPane.showInputDialog(
                        null, "selected color cell",
                        "select color", JOptionPane.PLAIN_MESSAGE,
                        null, colorNames, colorNames[0]
                );

                if (selectedColorName != null) {
                    Color selectedColor = switch (selectedColorName) {
                        case "Red" -> Color.RED;
                        case "Green" -> Color.GREEN;
                        case "Blue" -> Color.BLUE;
                        case "Yellow" -> Color.YELLOW;
                        default -> null;
                    };

                    if (selectedColor != null) {
                        board.setCell(row, col, "color", false, selectedColor);
                        button.setBackground(selectedColor);
                        availableColors.remove(selectedColor);
                    }
                }
            }
            case 2 -> {
                board.setCell(row, col,"justone", false, Color.GRAY);
                button.setText("X");
                button.setBackground(Color.GRAY);
            }
            case 3 -> {
                board.setCell(row, col,"null", false, Color.BLACK);
                button.setText("");
                button.setBackground(Color.BLACK);
            }
            case 4->{
                board.setCell(row,col,"nothing",false,Color.darkGray);
                button.setText("");
                button.setBackground(Color.darkGray);
            }
            case 5->{
                board.printBoard();
            }
            case 6->{
                board.printBoardtype();
            }
        }
        frame.revalidate();
        frame.repaint();
    }
}
