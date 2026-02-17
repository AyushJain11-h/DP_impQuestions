public class SubsetSum {

    public static boolean isSubsetSum(int[] nums, int sum) {
        boolean[] dp = new boolean[sum + 1];
        dp[0] = true; // Empty subset always makes sum 0

        for (int num : nums) {
            // Traverse backwards to avoid reuse of same element
            for (int j = sum; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[sum];
    }

    public static void main(String[] args) {
        int[] nums = {3, 34, 4, 12, 5, 2};
        int sum = 9;

        System.out.println(isSubsetSum(nums, sum)); // Output: true
    }
}

