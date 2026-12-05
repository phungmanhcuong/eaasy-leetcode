class Solution {
    public int maxNumOfMarkedIndices(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int pairs = 0;
        int j = (n + 1) / 2; // partners come from the upper half
        for (int i = 0; i < n / 2 && j < n; i++) {
            while (j < n && 2 * a[i] > a[j]) {
                j++; // too small to pair with a[i]
            }
            if (j < n) {
                pairs++;
                j++;
            }
        }
        return 2 * pairs;
    }
}
