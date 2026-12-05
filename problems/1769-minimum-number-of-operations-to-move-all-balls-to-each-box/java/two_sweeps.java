class Solution {
    public int[] minOperations(String boxes) {
        int n = boxes.length();
        int[] res = new int[n];
        int balls = 0; // balls seen so far
        int moves = 0; // moves to bring them all to the current box
        for (int i = 0; i < n; i++) { // balls coming from the left
            res[i] += moves;
            balls += boxes.charAt(i) - '0';
            moves += balls; // each of them is one step further from the next box
        }
        balls = 0;
        moves = 0;
        for (int i = n - 1; i >= 0; i--) { // balls coming from the right
            res[i] += moves;
            balls += boxes.charAt(i) - '0';
            moves += balls;
        }
        return res;
    }
}
