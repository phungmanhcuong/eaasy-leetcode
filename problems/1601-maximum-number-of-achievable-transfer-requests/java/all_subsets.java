class Solution {
    public int maximumRequests(int n, int[][] requests) {
        int r = requests.length;
        int best = 0;
        for (int mask = 0; mask < (1 << r); mask++) {
            int size = Integer.bitCount(mask);
            if (size <= best) {
                continue; // cannot beat the best anyway
            }
            int[] change = new int[n]; // people moving in minus people moving out
            for (int i = 0; i < r; i++) {
                if ((mask >> i & 1) == 1) {
                    change[requests[i][0]]--;
                    change[requests[i][1]]++;
                }
            }
            boolean balanced = true;
            for (int c : change) {
                if (c != 0) {
                    balanced = false;
                    break;
                }
            }
            if (balanced) {
                best = size;
            }
        }
        return best;
    }
}
