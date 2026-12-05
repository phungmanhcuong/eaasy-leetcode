class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) {
                continue;
            }
            int d = c - '0';
            if (d > first) {
                second = first; // the old largest becomes the second largest
                first = d;
            } else if (d < first && d > second) {
                second = d; // a new second largest (different from the largest)
            }
        }
        return second;
    }
}
