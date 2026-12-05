class Solution {
    public int lastRemaining(int n) {
        int head = 1; // the first number still in the list
        int step = 1; // distance between neighbouring remaining numbers
        int remaining = n;
        boolean fromLeft = true;
        while (remaining > 1) {
            // the head is removed when sweeping from the left, or from the right with an odd count
            if (fromLeft || remaining % 2 == 1) {
                head += step;
            }
            remaining /= 2;
            step *= 2;
            fromLeft = !fromLeft;
        }
        return head;
    }
}
