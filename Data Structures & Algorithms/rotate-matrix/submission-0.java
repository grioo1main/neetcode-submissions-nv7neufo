class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int last = n - 1;

        for (int i = 0; i < n / 2; i++) {
            for (int j = i; j < last - i; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[last - j][i];
                matrix[last - j][i] = matrix[last - i][last - j];
                matrix[last - i][last - j] = matrix[j][last - i];
                matrix[j][last - i] = tmp;
            }
        }
    }
}