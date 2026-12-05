class Solution {
    public int distinctAverages(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        Set<Integer> sums = new HashSet<>(); // equal sums give equal averages
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            sums.add(a[i] + a[j]); // the smallest and largest left
        }
        return sums.size();
    }
}
