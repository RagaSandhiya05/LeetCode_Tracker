// Last updated: 12/7/2026, 1:14:33 PM
1// Minimum Number of Food Buckets to Feed the Hamsters
2class Solution {
3    public int minimumBuckets(String hamsters) {
4        if (hamsters.contains("HHH") || hamsters.startsWith("HH") ||
5            hamsters.endsWith("HH") || hamsters.equals("H")) {
6            return -1;
7        }
8        int wait = 0;
9        int res = 0;
10        int len = hamsters.length();
11        for (int i = 0; i < len; i++) {
12            if (hamsters.charAt(i) == 'H') {
13                wait++;
14                if (wait > 1) {
15                    wait--;
16                    res++;
17                }
18                if (i == len - 1) {
19                    res++;
20                }
21            } else {
22                if (wait > 0) {
23                    wait--;
24                    res++;
25                    if (i + 1 < len && hamsters.charAt(i + 1) == 'H') {
26                        i++;
27                    }
28                }
29            }
30        }
31        return res;
32    }
33}