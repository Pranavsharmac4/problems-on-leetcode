class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length, m = n + 1;
        double[] d = new double[m];
        d[0] = d[n] = Double.NaN;  // sentinels
        for (int j = 1; j < n; j++)
            d[j] = nums[j] - nums[j - 1];

        int[] left = new int[m], right = new int[m];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        for (int j = 1; j < m; j++)
            if (d[j] == d[j - 1])
                left[j] = left[j - 1] + 1;
        for (int j = m - 2; j >= 0; j--)
            if (d[j] == d[j + 1])
                right[j] = right[j + 1] + 1;

        int ans = Arrays.stream(left).max().getAsInt() + 1;  // a run and one free difference
        for (int j = 1; j < m - 2; j++) {
            double s = d[j] + d[j + 1];  // j replaced: both difs become s / 2
            int l = 2 * d[j - 1] == s ? left[j - 1] : 0;
            int r = 2 * d[j + 2] == s ? right[j + 2] : 0;
            ans = Math.max(ans, l + 2 + r);
        }

        return Math.min(ans, n - 1) + 1;
    }
}