class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        if (text1.length() > text2.length())
            return longestCommonSubsequence(text2, text1);

        int[][] dp = new int[text1.length() + 1][text2.length() + 1];
        for (int i = 0; i < text1.length(); i++) dp[i][0] = 0;
        for (int i = 0; i < text2.length(); i++) dp[0][i] = 0;

        for (int i = text1.length() - 1; i >= 0; i--) {
            for (int j = text2.length() - 1; j >= 0; j--) {
                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[i][j] = dp[i + 1][j + 1] + 1;
                } else
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
            }
        }

        return dp[0][0];
    }

  
}
