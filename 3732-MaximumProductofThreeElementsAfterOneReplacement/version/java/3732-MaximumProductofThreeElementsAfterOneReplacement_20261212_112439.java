// Last updated: 12/12/2026, 11:24:39 AM
1// Maximum Product of Three Elements After One Replacement
2class Solution {
3    public long maxProduct(int[] nums) {
4        long a = 0;
5        long b = 0;
6        for(int num : nums) {
7            num = Math.abs(num);
8            if(num > a) {
9                b = a;
10                a = num;
11            }
12            else if (num > b) {
13                b = num;
14            }
15        }
16        return a * b * 100000;
17    }
18}
19           