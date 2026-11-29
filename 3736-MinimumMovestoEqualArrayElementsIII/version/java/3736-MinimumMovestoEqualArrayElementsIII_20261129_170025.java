// Last updated: 11/29/2026, 5:00:25 PM
1// Minimum Moves to Equal Array Elements III
2class Solution {
3    public int minMoves(int[] nums) {
4        int maxVal = nums[0];
5        int sum = 0;
6        for(int num : nums) {
7            maxVal = Math.max(maxVal, num);
8            sum = sum + num;
9        }
10        return maxVal * nums.length - sum;
11    }
12}