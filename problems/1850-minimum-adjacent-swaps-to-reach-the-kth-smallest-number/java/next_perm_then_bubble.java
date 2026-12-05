class Solution {
    public int getMinSwaps(String num, int k) {
        char[] target = num.toCharArray();
        for (int i = 0; i < k; i++) {
            nextPermutation(target);
        }
        char[] cur = num.toCharArray();
        int swaps = 0;
        for (int i = 0; i < cur.length; i++) {
            int j = i;
            while (cur[j] != target[i]) {
                j++; // the nearest copy of the digit needed at position i
            }
            while (j > i) { // move it left one neighbour swap at a time
                char t = cur[j];
                cur[j] = cur[j - 1];
                cur[j - 1] = t;
                j--;
                swaps++;
            }
        }
        return swaps;
    }

    private void nextPermutation(char[] a) {
        int i = a.length - 2;
        while (i >= 0 && a[i] >= a[i + 1]) {
            i--;
        }
        int j = a.length - 1;
        while (a[j] <= a[i]) {
            j--;
        }
        char t = a[i];
        a[i] = a[j];
        a[j] = t;
        for (int l = i + 1, r = a.length - 1; l < r; l++, r--) {
            t = a[l];
            a[l] = a[r];
            a[r] = t;
        }
    }
}
