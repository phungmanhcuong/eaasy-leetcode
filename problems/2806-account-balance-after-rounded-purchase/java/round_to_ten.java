class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        return 100 - (purchaseAmount + 5) / 10 * 10; // nearest multiple of 10, a 5 rounds up
    }
}
