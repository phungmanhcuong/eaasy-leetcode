class Solution {
    public int maxSatisfaction(int[] satisfaction) {
        int[] s = satisfaction.clone();
        Arrays.sort(s);
        int total = 0; // like-time coefficient of the chosen dishes
        int suffix = 0; // sum of the chosen dishes
        for (int i = s.length - 1; i >= 0; i--) { // best dishes first
            if (suffix + s[i] <= 0) {
                break; // adding this dish (and every worse one) would not help
            }
            suffix += s[i];
            total += suffix; // every chosen dish moves one time slot later
        }
        return total;
    }
}
