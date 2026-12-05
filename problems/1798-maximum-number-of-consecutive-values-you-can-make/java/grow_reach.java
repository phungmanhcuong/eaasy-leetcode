class Solution {
    public int getMaximumConsecutive(int[] coins) {
        int[] c = coins.clone();
        Arrays.sort(c);
        int reach = 0; // every value 0..reach can be made
        for (int coin : c) {
            if (coin > reach + 1) {
                break; // reach + 1 can never be made
            }
            reach += coin; // old values plus this coin cover up to reach + coin
        }
        return reach + 1; // the values 0..reach
    }
}
