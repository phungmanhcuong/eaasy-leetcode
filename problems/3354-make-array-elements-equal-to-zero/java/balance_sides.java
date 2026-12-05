class Solution {
    public int countValidSelections(int[] nums) {
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        int left = 0; // sum of everything before i
        int count = 0;
        for (int x : nums) {
            if (x == 0) {
                int right = total - left;
                if (left == right) {
                    count += 2; // both directions work
                } else if (Math.abs(left - right) == 1) {
                    count += 1; // only the direction towards the bigger side
                }
            }
            left += x;
        }
        return count;
    }
}
