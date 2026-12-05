class Solution {
    public int minimumCost(int[] cost) {
        int[] c = cost.clone();
        Arrays.sort(c);
        int total = 0;
        for (int i = c.length - 1, k = 0; i >= 0; i--, k++) { // from the most expensive down
            if (k % 3 != 2) {
                total += c[i]; // every third candy is free
            }
        }
        return total;
    }
}
