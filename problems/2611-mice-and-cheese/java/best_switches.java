class Solution {
    public int miceAndCheese(int[] reward1, int[] reward2, int k) {
        int n = reward1.length;
        int total = 0;
        int[] gain = new int[n]; // what we gain by giving cheese i to the first mouse instead
        for (int i = 0; i < n; i++) {
            total += reward2[i]; // start: the second mouse eats everything
            gain[i] = reward1[i] - reward2[i];
        }
        Arrays.sort(gain);
        for (int i = 0; i < k; i++) {
            total += gain[n - 1 - i]; // the k biggest gains (even if negative: exactly k are required)
        }
        return total;
    }
}
