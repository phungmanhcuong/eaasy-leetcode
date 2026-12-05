class Solution {
    public int countSpecialIntegers(int[] nums) {
        int[] first = new int[101];
        int[] last = new int[101];
        int[] count = new int[101];
        Arrays.fill(first, -1);
        for (int i = 0; i < nums.length; i++) {
            int v = nums[i];
            if (first[v] < 0) {
                first[v] = i;
            }
            last[v] = i;
            count[v]++;
        }
        int special = 0;
        for (int v = 0; v <= 100; v++) {
            if (count[v] > 0 && last[v] - first[v] + 1 == count[v]) {
                special++; // no other value inside its span
            }
        }
        return special;
    }
}
