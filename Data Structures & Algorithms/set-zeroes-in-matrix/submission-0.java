class Solution {
    public void setZeroes(int[][] matrix) {
        List<int[]> map = new ArrayList<>();
        int n = matrix.length;
        int m = matrix[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++)
                if (matrix[i][j] == 0)
                    map.add(new int[] {i, j});
        }
        for (int[] rc : map) {
            for (int i = 0; i < n; i++) {
                matrix[i][rc[1]] = 0;
            }
            for (int j = 0; j < m; j++) {
                matrix[rc[0]][j] = 0;
            }
        }
    }
}
