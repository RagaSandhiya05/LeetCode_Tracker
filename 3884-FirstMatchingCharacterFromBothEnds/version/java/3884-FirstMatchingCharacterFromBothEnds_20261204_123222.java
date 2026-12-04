// Last updated: 12/4/2026, 12:32:22 PM
1// First Matching Character From Both Ends
2class Solution {
3    public int firstMatchingIndex(String s) {
4        int n = s.length();
5        for(int i = 0; i < n; i++){
6            if(s.charAt(i) == s.charAt(n - i - 1)) {
7                return i;
8            }
9        }
10        return -1;
11    }
12}
13          