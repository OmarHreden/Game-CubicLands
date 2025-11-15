package Game;

import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LevelGame {

    public static Board loadLevel(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            // أولاً نقرأ كل السطور لتحديد عدد الصفوف والأعمدة
            String line;
            int rows = 0;
            int cols = 0;
            java.util.List<String[]> tempData = new java.util.ArrayList<>();

            while ((line = br.readLine()) != null) {
                String[] tokens = line.trim().split("\\s+");
                tempData.add(tokens);
                rows++;
                cols = Math.max(cols, tokens.length);
            }

            Board board = new Board(rows, cols);

            // تحويل الرموز إلى خلايا
            for (int i = 0; i < rows; i++) {
                String[] tokens = tempData.get(i);
                for (int j = 0; j < tokens.length; j++) {
                    String token = tokens[j];
                    if (token.isEmpty()) continue;

                    String type = "ok";
                    Color color = Color.WHITE;

                    char firstChar = token.charAt(0);
                    char secondChar = token.length() > 1 ? token.charAt(1) : ' ';

                    switch (firstChar) {
                        case 'B' -> { type = "null"; color = Color.BLACK; }
                        case 'O' -> { type = "ok"; color = Color.WHITE; }
                        case 'N' -> { type = "nothing"; color = Color.GRAY; }
                        case 'C' -> { type = "color"; color = getColorFromChar(secondChar); }
                        case 'P' -> {
                            type = "player";
                            color = getColorFromChar(secondChar);
                            board.addPlayer(i, j, color);
                        }
                    }

                    board.setCell(i, j, type, false, color);
                }
            }

            return board;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static Color getColorFromChar(char c) {
        return switch (c) {
            case 'R' -> Color.RED;
            case 'G' -> Color.GREEN;
            case 'B' -> Color.BLUE;
            case 'Y' -> Color.YELLOW;
            default -> Color.WHITE;
        };
    }
}
