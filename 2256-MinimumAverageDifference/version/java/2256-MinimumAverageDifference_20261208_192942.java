// Last updated: 12/8/2026, 7:29:42 PM
1// Minimum Average Difference
2class Solution {
3    public int minimumAverageDifference(int[] nums) {
4        int n = nums.length, ans = 0;
5        long total = 0, left = 0, best = Long.MAX_VALUE;
6        for(int x : nums)
7        total = total + x;
8        for(int i = 0; i < n; i++) {
9            left = left + nums[i];
10            long diff = Math.abs(left / (i + 1) - (total - left) / Math.max(n - i - 1, 1));
11            if(diff < best) {
12                best = diff;
13                ans = i;
14            }
15        }
16        return ans;
17    }
18}
19          