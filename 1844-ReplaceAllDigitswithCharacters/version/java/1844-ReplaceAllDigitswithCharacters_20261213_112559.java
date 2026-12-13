// Last updated: 12/13/2026, 11:25:59 AM
1// Replace All Digits with Characters
2class Solution {
3    public String replaceDigits(String s) {
4        char[] chars = s.toCharArray();
5        for(int i = 1; i < chars.length; i = i + 2) {
6            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
7        }
8        return new String(chars);
9    }
10}
11
12      