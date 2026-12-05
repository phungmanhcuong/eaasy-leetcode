class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int left = 0;
        int right = 0;
        int free = 0;
        for (char c : moves.toCharArray()) {
            if (c == 'L') {
                left++;
            } else if (c == 'R') {
                right++;
            } else {
                free++;
            }
        }
        return Math.abs(left - right) + free; // all free moves go the same way
    }
}
