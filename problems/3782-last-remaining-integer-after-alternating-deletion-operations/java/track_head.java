class Solution {
    public long lastInteger(long n) {
        long head = 1; // first number left
        long step = 1; // gap between neighbours left
        long count = n;
        boolean fromLeft = true;
        while (count > 1) {
            if (!fromLeft && count % 2 == 0) {
                head += step; // from the right with an even count, the first number is deleted
            }
            step *= 2;
            count = (count + 1) / 2; // every second number goes
            fromLeft = !fromLeft;
        }
        return head;
    }
}
