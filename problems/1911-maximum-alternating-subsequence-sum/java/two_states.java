class Solution {
    public long maxAlternatingSum(int[] nums) {
        long addNext = 0; // best sum so far whose next chosen number is added (an even count chosen)
        long subNext = Long.MIN_VALUE / 2; // best sum whose next chosen number is subtracted
        for (int x : nums) {
            long newSub = Math.max(subNext, addNext + x); // choose x as an added number
            long newAdd = Math.max(addNext, subNext - x); // choose x as a subtracted number
            subNext = newSub;
            addNext = newAdd;
        }
        return Math.max(subNext, addNext);
    }
}
