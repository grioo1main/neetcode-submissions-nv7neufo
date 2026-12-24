class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        for (int layer = 0; layer < n / 2; layer++) {
            int first = layer;
            int last = n - 1 - layer;

            for (int offset = 0; offset < last - layer; offset++) {
                int top = first;
                int bottom = last;
                int left = first + offset;
                int right = last - offset;

                int saved = matrix[top][left];
                matrix[top][left] = matrix[right][first];
                matrix[right][first] = matrix[bottom][right];
                matrix[bottom][right] = matrix[left][last];
                matrix[left][last] = saved;
            }
        }
    }
}