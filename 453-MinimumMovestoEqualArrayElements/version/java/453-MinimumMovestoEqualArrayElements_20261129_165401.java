// Last updated: 11/29/2026, 4:54:01 PM
1// Minimum Moves to Equal Array Elements
2class Solution {
3    public int minMoves(int[] nums) {
4        int mn = Integer.MAX_VALUE;
5        for(int x : nums)
6        if(x < mn)
7        mn = x;
8        long moves = 0;
9        for(int x : nums)
10        moves = moves + x - mn;
11        return (int) moves;
12    }
13}
14   