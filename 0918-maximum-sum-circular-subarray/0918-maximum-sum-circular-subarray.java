class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int cs = 0;
        int ms = Integer.MIN_VALUE;

        int minCs = 0;
        int minSum = Integer.MAX_VALUE;

        int totalSum = 0;

        for (int i = 0; i < nums.length; i++) {

            totalSum += nums[i];

            // Maximum Kadane's Algorithm
            cs += nums[i];
            ms = Math.max(cs, ms);

            if (cs < 0) {
                cs = 0;
            }

            // Minimum Kadane's Algorithm
            minCs += nums[i];
            minSum = Math.min(minCs, minSum);

            if (minCs > 0) {
                minCs = 0;
            }
        }

        // Handle all negative elements
        if (ms < 0) {
            return ms;
        }

        int circularSum = totalSum - minSum;

        return Math.max(ms, circularSum);
    }
}