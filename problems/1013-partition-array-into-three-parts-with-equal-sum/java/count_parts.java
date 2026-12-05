class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int total = 0;
        for (int x : arr) {
            total += x;
        }
        if (total % 3 != 0) {
            return false;
        }
        int target = total / 3;
        int parts = 0;
        int running = 0;
        for (int x : arr) {
            running += x;
            if (running == target) {
                parts++; // close a part as early as possible
                running = 0;
            }
        }
        return parts >= 3; // extra parts (possible only when the target is 0) can be merged
    }
}
