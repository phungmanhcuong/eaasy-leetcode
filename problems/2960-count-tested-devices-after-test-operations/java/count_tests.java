class Solution {
    public int countTestedDevices(int[] batteryPercentages) {
        int tested = 0;
        for (int b : batteryPercentages) {
            if (b - tested > 0) { // every earlier test lowered this battery by 1
                tested++;
            }
        }
        return tested;
    }
}
