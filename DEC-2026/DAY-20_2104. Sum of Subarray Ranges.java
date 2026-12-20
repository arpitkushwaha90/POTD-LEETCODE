class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                var stats = Arrays.stream(nums, i, j + 1).summaryStatistics();
                ans += (long) stats.getMax() - stats.getMin();
            }
        }

        return ans;
    }
}
