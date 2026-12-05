class Solution {
    public void wiggleSort(int[] nums) {
        int[] count = new int[5001]; // values are 0..5000
        for (int x : nums) {
            count[x]++;
        }
        int v = 5000;
        // the largest values go to the odd positions (the peaks), then the rest to the even positions (the valleys)
        for (int start = 1; start >= 0; start--) {
            for (int i = start; i < nums.length; i += 2) {
                while (count[v] == 0) {
                    v--;
                }
                nums[i] = v;
                count[v]--;
            }
        }
    }
}
