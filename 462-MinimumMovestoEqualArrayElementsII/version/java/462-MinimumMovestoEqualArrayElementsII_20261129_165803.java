// Last updated: 11/29/2026, 4:58:03 PM
1// Minimum Moves to Equal Array Elements II
2class Solution {
3    public int minMoves2(int[] nums) {
4        Arrays.sort(nums);
5        int median = nums[nums.length / 2];
6        long moves = 0;
7        for(int num : nums) {
8            moves = moves + Math.abs(num - median);
9        }
10        return (int) moves;
11    }
12}
13       