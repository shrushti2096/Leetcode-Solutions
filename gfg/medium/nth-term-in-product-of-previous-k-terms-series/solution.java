
class Solution {

    static final long MOD = 1000000007;

    // Modular exponentiation
    long power(long a, long b) {
        long result = 1;

        while (b > 0) {
            if ((b & 1) == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b = b / 2;
        }

        return result;
    }

    public int findNthTerm(int n, int[] arr) {

        int k = arr.length;

        long[] dp = new long[n + 1];

        // First k terms
        for (int i = 0; i < k; i++) {
            dp[i] = arr[i];
        }

        // Calculate F(k)
        long product = 1;

        for (int i = 0; i < k; i++) {
            product = (product * dp[i]) % MOD;
        }

        dp[k] = product;

        // Calculate remaining terms
        for (int i = k + 1; i <= n; i++) {

            long inverse = power(dp[i - k - 1], MOD - 2);

            dp[i] = (dp[i - 1] * dp[i - 1]) % MOD;

            dp[i] = (dp[i] * inverse) % MOD;
        }

        return (int) dp[n];
    }
}
