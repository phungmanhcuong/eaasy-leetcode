class Solution {
    public int minGroupsForValidAssignment(int[] balls) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int b : balls) {
            count.merge(b, 1, Integer::sum);
        }
        int smallest = Integer.MAX_VALUE;
        for (int c : count.values()) {
            smallest = Math.min(smallest, c);
        }
        for (int k = smallest; k >= 1; k--) { // boxes hold k or k + 1 balls; bigger k = fewer boxes
            int boxes = 0;
            boolean ok = true;
            for (int c : count.values()) {
                int g = (c + k) / (k + 1); // as few boxes as possible: fill them with k + 1
                if ((long) g * k > c) {
                    ok = false; // too few balls to put at least k in each box
                    break;
                }
                boxes += g;
            }
            if (ok) {
                return boxes;
            }
        }
        return balls.length; // never reached: k = 1 always works
    }
}
