package Game;
import java.awt.Color;

public class Board {
    private int rows;
    private int cols;
    private Cell[][] grid;
    private Player player = null;
    private boolean playerExists = false;
    public static final Color[] ALLOWED_COLORS = {
            Color.RED, Color.GREEN, Color.YELLOW, Color.BLUE
    };

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new Cell[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(i==0||j==0||i==rows-1||j==cols-1){
                    grid[i][j]=new Cell("null", Color.BLACK);
                }else {
                grid[i][j] = new Cell("ok", Color.WHITE);
                }
            }
        }
    }

    public boolean addPlayer(int row, int col, Color color) {
        if (player != null) {
            System.out.println("you add mor than one player");
            return false;
        }

        player = new Player(row, col, color);
        grid[row][col].setPlayer(true);
        grid[row][col].setColor(color);
        grid[row][col].setHasPlayer(true);
        playerExists=true;
        System.out.println("plauer in "+row+"and "+"col");
        return true;
    }
    public void setPlayerPosition(int row, int col, Color color) {
        this.player.row = row;
        this.player.col= col;
        this.player.color = color;
    }
    public int getPlayerRow() { return player.row; }
    public int getPlayerCol() { return player.col; }
    public Color getPlayerColor() { return player.color; }
    public void setCell(int row, int col,String type, boolean hasPlayer, Color color) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return;
        }
        Cell cell = grid[row][col];
        if (hasPlayer) {
            if (playerExists) {
                System.out.println("erorr dont enter more one player");
                return;
            } else {
                cell.setHasPlayer(true);
                cell.setType(type);
                cell.setColor(color);
                playerExists = true;
                return;
            }
        }
            cell.setHasPlayer(false);
            cell.setType(type);
            cell.setColor(color);
        }

    public void printBoardtype() {
        System.out.println("===  Board ===");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Cell cell = grid[i][j];

                String symbol;
                if (cell.getType().equals("player")) {
                    symbol = "P";
                } else if (cell.type.equals("null") ) {
                    symbol = "N";
                } else {
                    switch (cell.type) {
                        case "color" -> symbol = "C";
                        case "ok" -> symbol = "O";
                        case "nothing" -> symbol = "X";
                        case "justone" -> symbol = "J";
                        default -> symbol = "-";
                    }
                }
                System.out.print(symbol + "  ");
            }
            System.out.println();
        }
        System.out.println("======================");
    }

    public void printBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Cell cell = grid[i][j];
                Color c = cell.getColor();

                if (cell.hasPlayer()) {
                    System.out.print("P ");
                } else if (c.equals(Color.BLACK)) {
                    System.out.print("B ");
                } else if (c.equals(Color.WHITE)) {
                    System.out.print("W ");
                } else if (c.equals(Color.GRAY)) {
                    System.out.print("G ");
                } else if (c.equals(Color.RED)) {
                    System.out.print("R ");
                } else if (c.equals(Color.GREEN)) {
                    System.out.print("G ");
                } else if (c.equals(Color.BLUE)) {
                    System.out.print("U "); // Blue
                } else if (c.equals(Color.YELLOW)) {
                    System.out.print("Y ");
                } else {
                    System.out.print("? ");
                }
            }
            System.out.println();
        }
        System.out.println("-----------------------");
    }

    public Cell getCell(int row, int col) {
        return grid[row][col];
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
public boolean Existplayer (){
        return playerExists;
}


    public static class Cell {
        private boolean hasPlayer;
        public String type; //  فارغة =null \ نمر عليها مرة واحدة =justone\ لا تتلون بس نمر عليها = nothing \ لها لون اساسي اربعة فقط =color  \ قابلة للتلون =ok\ فيها لاعب = player
        private Color color;
        public Cell ( String type, Color color) {
            this.type = type;
            this.color = color;
        }
        public void setPlayer(boolean hasPlayer) {
            this.hasPlayer = hasPlayer;
        }
        public boolean hasPlayer() { return hasPlayer; }
        public void setHasPlayer(boolean hasPlayer) { this.hasPlayer = hasPlayer; }
//        public void setPlayer(player p ){this.p=p;}
        public String getType( ) {
            return type;
        }
        public void setType(String type) { this.type = type; }

        public Color getColor() { return color; }
        public void setColor(Color color) { this.color = color; }
    }
    public class Player {
        private int row;
        private int col;
        private Color color;
        public Player(int row, int col, Color color) {
            this.row = row;
            this.col = col;
            this.color = color;
        }

        public int getRow() { return row; }
        public int getCol() { return col; }
        public Color getColor() { return color; }

        public void setPosition(int newRow, int newCol) {
            this.row = newRow;
            this.col = newCol;
        }
    }


}
