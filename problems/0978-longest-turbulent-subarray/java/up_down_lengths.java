class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int up = 1; // longest turbulent subarray ending here whose last step went up
        int down = 1; // ... whose last step went down
        int best = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                up = down + 1; // a rise continues a run that ended with a fall
                down = 1;
            } else if (arr[i] < arr[i - 1]) {
                down = up + 1;
                up = 1;
            } else {
                up = 1;
                down = 1; // equal neighbours end every run
            }
            best = Math.max(best, Math.max(up, down));
        }
        return best;
    }
}
