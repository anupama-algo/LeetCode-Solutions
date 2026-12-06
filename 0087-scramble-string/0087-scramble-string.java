
class Solution {
    private Boolean[][][] dp;

    public boolean isScramble(String s1, String s2) {
        int n = s1.length();

        dp = new Boolean[n][n][n + 1];

        return solve(s1, s2, 0, 0, n);
    }

    private boolean solve(String s1, String s2, int i, int j, int len) {

        // If both substrings are equal
        if (s1.substring(i, i + len).equals(s2.substring(j, j + len))) {
            return true;
        }

        // Check previously calculated result
        if (dp[i][j][len] != null) {
            return dp[i][j][len];
        }

        // Check whether both substrings contain same characters
        int[] freq = new int[26];

        for (int k = 0; k < len; k++) {
            freq[s1.charAt(i + k) - 'a']++;
            freq[s2.charAt(j + k) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return dp[i][j][len] = false;
            }
        }

        // Try every possible split
        for (int k = 1; k < len; k++) {

            // Case 1: No swap
            boolean noSwap =
                solve(s1, s2, i, j, k) &&
                solve(s1, s2, i + k, j + k, len - k);

            if (noSwap) {
                return dp[i][j][len] = true;
            }

            // Case 2: Swap
            boolean swap =
                solve(s1, s2, i, j + len - k, k) &&
                solve(s1, s2, i + k, j, len - k);

            if (swap) {
                return dp[i][j][len] = true;
            }
        }

        return dp[i][j][len] = false;
    }
}
