class Solution {
    public int minLengthAfterRemovals(String s) {
        int a = 0;
        for (char c : s.toCharArray()) {
            if (c == 'a') {
                a++;
            }
        }
        int b = s.length() - a;
        return Math.abs(a - b); // removals never change the difference
    }
}
