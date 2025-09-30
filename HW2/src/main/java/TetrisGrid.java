//
// TetrisGrid encapsulates a tetris board and has
// a clearRows() capability.

public class TetrisGrid {
    private boolean[][] grid;

    /**
     * Constructs a new instance with the given grid.
     * Does not make a copy.
     *
     * @param grid
     */
    public TetrisGrid(boolean[][] grid) {
        this.grid = grid;
    }

    /**
     * Does row-clearing on the grid (see handout).
     */
    public void clearRows() {
        for (int y = 0; y < grid[0].length; y++) {
            boolean b = true;
            for (int x = 0; x < grid.length; x++) {
                if (!grid[x][y]) {
                    b = false;
                }
            }
            if (b) {
                for (int i = y; i < grid[0].length; i++) {
                    for (int x = 0; x < grid.length; x++) {
                        if (i == grid[0].length - 1) {
                            grid[x][i] = false;
                        } else {
                            grid[x][i] = grid[x][i + 1];
                        }
                    }
                }
                y--;
            }
        }
    }

    /**
     * Returns the internal 2d grid array.
     *
     * @return 2d grid array
     */
    boolean[][] getGrid() {
        return grid;
    }
}
