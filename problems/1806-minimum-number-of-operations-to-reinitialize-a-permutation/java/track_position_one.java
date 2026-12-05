class Solution {
    public int reinitializePermutation(int n) {
        int pos = 1;
        int steps = 0;
        do {
            // the operation puts arr[i / 2] (even i) or arr[n / 2 + (i - 1) / 2] (odd i) at index i;
            // so the value at index p moves to 2p (p < n/2) or to 2(p - n/2) + 1 (p >= n/2)
            pos = pos < n / 2 ? 2 * pos : 2 * (pos - n / 2) + 1;
            steps++;
        } while (pos != 1);
        return steps;
    }
}
