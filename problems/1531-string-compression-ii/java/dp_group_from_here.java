class Solution {
    public int getLengthOfOptimalCompression(String s, int k) {
        int n = s.length();
        int[][] best = new int[n + 1][k + 1]; // best[i][left]: shortest encoding of s[i..] with `left` deletions
        for (int i = n - 1; i >= 0; i--) {
            for (int left = 0; left <= k; left++) {
                int value = Integer.MAX_VALUE;
                if (left > 0) {
                    value = best[i + 1][left - 1]; // delete s[i]
                }
                int same = 0;
                int deleted = 0; // other letters deleted so the group stays together
                for (int j = i; j < n; j++) {
                    if (s.charAt(j) == s.charAt(i)) {
                        same++;
                    } else if (++deleted > left) {
                        break;
                    }
                    value = Math.min(value, encodedLength(same) + best[j + 1][left - deleted]);
                }
                best[i][left] = value;
            }
        }
        return best[0][k];
    }

    /** Length of one group: the letter plus its count if the count is above 1. */
    private int encodedLength(int count) {
        if (count == 1) {
            return 1;
        }
        return count < 10 ? 2 : count < 100 ? 3 : 4;
    }
}
