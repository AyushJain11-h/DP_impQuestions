public class DecodeWays {

    public static int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0')
            return 0;

        int prev2 = 1; // dp[i-2]
        int prev1 = 1; // dp[i-1]

        for (int i = 1; i < s.length(); i++) {
            int curr = 0;

            // Single digit decode
            if (s.charAt(i) != '0') {
                curr += prev1;
            }

            // Two digit decode
            int twoDigit = Integer.parseInt(s.substring(i - 1, i + 1));
            if (twoDigit >= 10 && twoDigit <= 26) {
                curr += prev2;
            }

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        String s = "226";
        System.out.println(numDecodings(s)); // Output: 3
    }
}

