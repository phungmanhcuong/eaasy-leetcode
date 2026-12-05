class Solution {
    public int getWinner(int[] arr, int k) {
        int champion = arr[0];
        int wins = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > champion) {
                champion = arr[i]; // a new champion, with one win so far
                wins = 1;
            } else {
                wins++;
            }
            if (wins == k) {
                return champion;
            }
        }
        return champion; // the maximum: it would win every later round anyway
    }
}
