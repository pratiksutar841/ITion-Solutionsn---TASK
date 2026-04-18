// Task3_Orchard.java
import java.util.ArrayList;
import java.util.List;

public class Task3_Orchard {
    
    /**
     * Approach:
     * We use Depth-First Search (DFS) to traverse the given matrix and find connected components.
     * - We iterate through every cell in the matrix.
     * - If we find a 'T' (Tree), it means we have discovered a new disjoint orchard.
     * - We run a recursive DFS starting from this tree to find all connected trees. 
     *   The problem statement specifies that trees can be connected vertically, horizontally, or diagonally.
     *   Hence, we explore all 8 adjacent directions for any 'T' cell.
     * - During the DFS, we accumulate the tree count to determine the size of the orchard.
     * - To avoid recounting and infinite looping, we mark trees as visited by changing them to 'O'.
     * - We collect the total size of each discovered orchard in a list.
     */
    
    // Arrays to simplify exploring 8 adjacent directions
    private static final int[] ROW_OFFSETS = {-1, -1, -1,  0, 0,  1, 1, 1};
    private static final int[] COL_OFFSETS = {-1,  0,  1, -1, 1, -1, 0, 1};

    public static List<Integer> computeOrchardSizes(char[][] grid) {
        List<Integer> sizes = new ArrayList<>();
        if (grid == null || grid.length == 0) {
            return sizes;
        }

        int rows = grid.length;
        int cols = grid[0].length;

        // Traverse the entire grid cell by cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 'T') {
                    // Encountered an unvisited tree, start a DFS to find the full size of this orchard
                    int size = dfs(grid, i, j, rows, cols);
                    sizes.add(size);
                }
            }
        }

        return sizes;
    }

    private static int dfs(char[][] grid, int row, int col, int rows, int cols) {
        // Base case: check boundary limits and condition (it must be a Tree)
        if (row < 0 || row >= rows || col < 0 || col >= cols || grid[row][col] != 'T') {
            return 0;
        }

        // Mark current tree as visited by mutating it from 'T' to 'O'
        grid[row][col] = 'O';
        int size = 1;

        // Visit all 8 neighboring directions (horizontal, vertical, diagonal)
        for (int i = 0; i < 8; i++) {
            int newRow = row + ROW_OFFSETS[i];
            int newCol = col + COL_OFFSETS[i];
            size += dfs(grid, newRow, newCol, rows, cols);
        }

        return size;
    }

    public static void main(String[] args) {
        System.out.println("Task 3: Compute Orchard Sizes");
        // Example input matrix:
        char[][] matrix = {
            {'O','T','O','O'},
            {'O','T','O','T'},
            {'T','T','O','T'},
            {'O','T','O','T'}
        };

        System.out.println("Matrix:");
        // It's good to print the matrix for context, but we will use a copy if we want to print original again
        // since our function modifies the array.
        for(char[] row : matrix) {
            for (char c: row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }

        // Calling the method to compute sizes
        List<Integer> orchardSizes = computeOrchardSizes(matrix);
        
        // Formatting Output
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < orchardSizes.size(); i++) {
            sb.append(orchardSizes.get(i));
            if(i != orchardSizes.size() - 1) {
                sb.append(", ");
            }
        }
        System.out.println("Output: " + sb.toString());
        System.out.println();
    }
}
