class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        int[] first = new int[n]; // waiting for their first bigger number (values going down)
        int[] second = new int[n]; // seen one bigger number, waiting for the second
        int f = 0;
        int s = 0;
        int[] moving = new int[n];
        for (int i = 0; i < n; i++) {
            while (s > 0 && nums[second[s - 1]] < nums[i]) {
                res[second[--s]] = nums[i]; // this is their second bigger number
            }
            int m = 0;
            while (f > 0 && nums[first[f - 1]] < nums[i]) {
                moving[m++] = first[--f]; // this is their first bigger number
            }
            for (int k = m - 1; k >= 0; k--) {
                second[s++] = moving[k]; // keep their order so `second` stays sorted
            }
            first[f++] = i;
        }
        return res;
    }
}
