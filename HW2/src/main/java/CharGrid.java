// HW1 2-d array Problems
// CharGrid encapsulates a 2-d grid of chars and supports
// a few operations on the grid.

public class CharGrid {
    private char[][] grid;

    /**
     * Constructs a new CharGrid with the given grid.
     * Does not make a copy.
     *
     * @param grid
     */
    public CharGrid(char[][] grid) {
        this.grid = grid;
    }

    /**
     * Returns the area for the given char in the grid. (see handout).
     *
     * @param ch char to look for
     * @return area for given char
     */
    public int charArea(char ch) {
        int minX = grid[0].length;
        int minY = grid.length;
        int maxX = -1;
        int maxY = -1;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == ch) {
                    if (j < minX) {
                        minX = j;
                    }
                    if (i < minY) {
                        minY = i;
                    }
                    if (j > maxX) {
                        maxX = j;
                    }
                    if (i > maxY) {
                        maxY = i;
                    }
                }
            }
        }
        return (maxX - minX + 1) * (maxY - minY + 1);
    }

    /**
     * xác định chiều dài tối đa kéo về từng phía.
     *
     * @param x     tọa độ tâm
     * @param y     tọa độ tâm
     * @param direc hướng
     * @return chiều dài tối đa kéo về từng phía
     */
    private int lengthBranch(int x, int y, int direc) {
        int c = 0;
        int dx = 0;
        int dy = 0;
        if (direc == 1) {
            dx = 1;
        } else if (direc == 2) {
            dx = -1;
        } else if (direc == 3) {
            dy = 1;
        } else {
            dy = -1;
        }
        int i = x + dx;
        int j = y + dy;
        while (i >= 0 && j >= 0 && i < grid[0].length && j < grid.length
                && grid[j][i] == grid[y][x]) {
            c++;
            i += dx;
            j += dy;
        }
        return c;
    }

    /**
     * Returns the count of '+' figures in the grid (see handout).
     *
     * @return number of + in grid
     */
    public int countPlus() {
        int count = 0;
        for (int i = 1; i < grid.length - 1; i++) {
            for (int j = 1; j < grid[0].length - 1; j++) {
                int minLenBranch = Integer.MAX_VALUE;
                for (int k = 1; k <= 4; k++) {
                    minLenBranch = Math.min(minLenBranch, lengthBranch(j, i, k));
                }
                count += minLenBranch;
            }
        }
        return count;
    }

}
