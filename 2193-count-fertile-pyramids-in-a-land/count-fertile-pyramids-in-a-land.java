class Solution {
    public int countPyramids(int[][] grid) {
        int[][] copy = new int[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }

        int result = countI(grid);

        reverse(copy);

        result += countI(copy);

        return result;
    }

    public int countI(int[][] grid) {
        int result = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = rows - 2; i >= 0; i--) {
            for (int j = 1; j < cols - 1; j++) {

                if (grid[i][j] == 1) {
                    grid[i][j] = Math.min(
                        grid[i + 1][j - 1],
                        Math.min(grid[i + 1][j], grid[i + 1][j + 1])
                    ) + 1;

                    result += grid[i][j] - 1;
                }
            }
        }

        return result;
    }

    public void reverse(int[][] matrix) {
        int top = 0;
        int bottom = matrix.length - 1;

        while (top < bottom) {
            int[] temp = matrix[top];
            matrix[top] = matrix[bottom];
            matrix[bottom] = temp;

            top++;
            bottom--;
        }
    }
}