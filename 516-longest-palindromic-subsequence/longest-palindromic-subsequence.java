import java.util.*;

class Solution {
    public int longestPalindromeSubseq(String s) {

        int n = s.length();

        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(0, n - 1, s, dp);
    }

    public int solve(int i, int j, String s, int[][] dp) {

        // Base case: single character
        if (i == j) {
            return 1;
        }

        // Invalid range
        if (i > j) {
            return 0;
        }

        // Already calculated
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Characters match
        if (s.charAt(i) == s.charAt(j)) {

            dp[i][j] = 2 + solve(i + 1, j - 1, s, dp);

        } else {

            // Characters don't match
            dp[i][j] = Math.max(
                solve(i + 1, j, s, dp),
                solve(i, j - 1, s, dp)
            );
        }

        return dp[i][j];
    }
}