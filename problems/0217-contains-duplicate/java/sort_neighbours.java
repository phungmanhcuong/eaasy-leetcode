class Solution {
    public boolean containsDuplicate(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        for (int i = 1; i < a.length; i++) {
            if (a[i] == a[i - 1]) { // equal values are neighbours after sorting
                return true;
            }
        }
        return false;
    }
}
