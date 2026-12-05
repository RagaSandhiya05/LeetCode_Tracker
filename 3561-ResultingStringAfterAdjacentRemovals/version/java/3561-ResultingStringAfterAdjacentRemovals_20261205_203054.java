// Last updated: 12/5/2026, 8:30:54 PM
1// Resulting String After Adjacent Removals
2class Solution {
3    public String resultingString(String s) {
4        StringBuilder stack = new StringBuilder();
5        for(char ch : s.toCharArray()) {
6            int top = stack.length() - 1;
7            if(top >= 0 && (Math.abs(stack.charAt(top) - ch) == 1 || Math.abs(stack.charAt(top) - ch) == 25)) {
8                stack.deleteCharAt(top);
9            }
10            else {
11                stack.append(ch);
12            }
13        }
14        return stack.toString();
15    }
16}
17
18           