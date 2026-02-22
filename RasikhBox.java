import java.util.*;

public class RasikhBox {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        char[][] grid = new char[rows][cols];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                grid[i][j] = sc.next().charAt(0);

        int k = sc.nextInt();
        String[] moves = new String[k];
        for (int i = 0; i < k; i++) moves[i] = sc.next();

        for (String move : moves) {
            applyGravity(grid);
            grid = move.equals("right") ? rotate90Right(grid) : rotate90Left(grid);
        }
        applyGravity(grid);

        printGrid(grid);
    }

    private static void applyGravity(char[][] grid) {
        int r = grid.length, c = grid[0].length;
        for (int j = 0; j < c; j++) {
            int drop = r - 1;
            for (int i = r - 1; i >= 0; i--) {
                if (grid[i][j] == '*') {
                    grid[i][j] = '.';
                    grid[drop--][j] = '*';
                }
            }
        }
    }

    private static char[][] rotate90Right(char[][] grid) {
        int r = grid.length, c = grid[0].length;
        char[][] rotated = new char[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                rotated[j][r - 1 - i] = grid[i][j];
        return rotated;
    }

    private static char[][] rotate90Left(char[][] grid) {
        int r = grid.length, c = grid[0].length;
        char[][] rotated = new char[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                rotated[c - 1 - j][i] = grid[i][j];
        return rotated;
    }

    private static void printGrid(char[][] grid) {
        int r = grid.length, c = grid[0].length;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(grid[i][j]);
                if (j < c - 1) System.out.print(" ");
            }
            if (i < r - 1) System.out.println();
        }
    }
}
