package Leetcode;

class Solution {
    /*
     * for c1 (position i) in text1:
     * match with c2 (position j) in text2 (c1 == c2), combine with the longest
     * common subsequence of text1[:i-1], text2[:j-1], we have dp[i-1][j-1] + 1
     * or use the already existed sequence: dp[i-1][j], dp[i][j-1]
     *
     * dp[i][j]: longest common subsequence of text1[:i], text2[:j]
     * dp[i][j] = max(dp[i-1][j], dp[i][j-1], dp[i-1][j-1] + 1 if text1[i] ==
     * text2[j])
     */
    public static int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length(), m = text2.length();
        if (n <= 0 || m <= 0)
            return 0;
        int[][] dp = new int[n][m];

        // init value of [i][0] & [0][j]
        for (int i = 0; i < n; i++) {
            dp[i][0] = (text1.charAt(i) == text2.charAt(0) ? 1 : 0);
            if (i > 0) {
                dp[i][0] = Math.max(dp[i][0], dp[i - 1][0]);
            }
        }
        for (int j = 0; j < m; j++) {
            dp[0][j] = (text1.charAt(0) == text2.charAt(j) ? 1 : 0);
            if (j > 0) {
                dp[0][j] = Math.max(dp[0][j], dp[0][j - 1]);
            }
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = Math.max(dp[i][j], dp[i - 1][j]);
                dp[i][j] = Math.max(dp[i][j], dp[i][j - 1]);
                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j - 1] + 1);
                }
            }
        }

        return dp[n - 1][m - 1];
    }

    public static void main(String[] args) {
        String text1 = "abc";
        String text2 = "def";

        System.out.println(longestCommonSubsequence(text1, text2));
    }
}