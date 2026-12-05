class Solution {
    public int rotatedDigits(int n) {
        // state: 0 = invalid, 1 = valid but rotates to itself, 2 = valid and rotates to a different number
        int[] digitState = {1, 1, 2, 0, 0, 2, 2, 0, 1, 2};
        int[] state = new int[n + 1];
        int count = 0;
        for (int x = 0; x <= n; x++) {
            if (x < 10) {
                state[x] = digitState[x];
            } else {
                int head = state[x / 10];
                int tail = digitState[x % 10];
                if (head == 0 || tail == 0) {
                    state[x] = 0;
                } else {
                    state[x] = Math.max(head, tail); // "different" as soon as one part is different
                }
            }
            if (state[x] == 2) {
                count++;
            }
        }
        return count;
    }
}
