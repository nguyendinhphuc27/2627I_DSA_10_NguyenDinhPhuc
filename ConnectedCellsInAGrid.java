import java.io.*;
import java.util.*;

public class ConnectedCellsInAGrid {
    static int rows, cols;
    static int[][] grid;
    static boolean[][] visited;

    static final int[] DR = {-1, -1, -1,  0, 0,  1, 1, 1};
    static final int[] DC = {-1,  0,  1, -1, 1, -1, 0, 1};

    static int count_connected(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return 0;
        }
        if (visited[row][col] || grid[row][col] == 0) {
            return 0;
        }

        visited[row][col] = true;
        int count = 1;

        for (int i = 0; i < 8; i++) {
            count += count_connected(row + DR[i], col + DC[i]);
        }

        return count;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        rows = Integer.parseInt(line.trim());
        cols = Integer.parseInt(br.readLine().trim());

        grid = new int[rows][cols];
        visited = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int c = 0; c < cols; c++) {
                grid[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        int maxRegion = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !visited[r][c]) {
                    int regionSize = count_connected(r, c);
                    if (regionSize > maxRegion) {
                        maxRegion = regionSize;
                    }
                }
            }
        }

        System.out.println(maxRegion);
    }
}