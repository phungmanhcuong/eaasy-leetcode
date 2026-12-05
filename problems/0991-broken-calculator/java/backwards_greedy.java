class Solution {
    public int brokenCalc(int startValue, int target) {
        int operations = 0;
        while (target > startValue) {
            if (target % 2 == 0) {
                target /= 2; // undo a doubling
            } else {
                target++; // undo a decrement, to make the number even
            }
            operations++;
        }
        return operations + (startValue - target); // below the start only "undo decrement" steps remain
    }
}
