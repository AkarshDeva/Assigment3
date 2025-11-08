public class ques3 {
    public int totalNQueens(int n) {
        return solve(0, n, new boolean[n], new boolean[2 * n], new boolean[2 * n]);
    }

    private int solve(int row, int n, boolean[] cols, boolean[] diag1, boolean[] diag2) {
        if (row == n) return 1;
        int count = 0;
        for (int col = 0; col < n; col++) {
            if (!cols[col] && !diag1[row + col] && !diag2[row - col + n]) {
                cols[col] = diag1[row + col] = diag2[row - col + n] = true;
                count += solve(row + 1, n, cols, diag1, diag2);
                cols[col] = diag1[row + col] = diag2[row - col + n] = false;
            }
        }
        return count;
    }
}
