public class UniquePaths {

    public static int uniquePaths(int m, int n) {
        int[] dp = new int[n];

        // First row initialized to 1
        for (int j = 0; j < n; j++) {
            dp[j] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] = dp[j] + dp[j - 1];
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        int m = 3, n = 7;
        System.out.println(uniquePaths(m, n)); // Output: 28
    }
}

