class Solution {
    public int minimumAddedCoins(int[] coins, int target) {
        int[] c = coins.clone();
        Arrays.sort(c);
        long reach = 0; // every sum from 1 to reach can be made
        int added = 0;
        int i = 0;
        while (reach < target) {
            if (i < c.length && c[i] <= reach + 1) {
                reach += c[i++]; // this coin fills in reach + 1 .. reach + coin
            } else {
                reach += reach + 1; // add a coin of value reach + 1
                added++;
            }
        }
        return added;
    }
}
