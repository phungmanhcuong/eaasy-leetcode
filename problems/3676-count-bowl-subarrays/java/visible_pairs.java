class Solution {
    public long bowlSubarrays(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n]; // indexes with values going down
        int top = 0;
        long count = 0;
        for (int j = 0; j < n; j++) {
            while (top > 0 && nums[stack[top - 1]] < nums[j]) {
                int i = stack[--top]; // everything between i and j is smaller than nums[i]
                if (j - i >= 2) {
                    count++;
                }
            }
            if (top > 0 && j - stack[top - 1] >= 2) {
                count++; // the bigger number on top: everything between is smaller than nums[j]
            }
            stack[top++] = j;
        }
        return count;
    }
}
