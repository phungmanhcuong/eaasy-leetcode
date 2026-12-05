class Solution {
    public String kthLargestNumber(String[] nums, int k) {
        String[] a = nums.clone();
        // a longer number is bigger; equal lengths compare like words
        Arrays.sort(a, (x, y) -> x.length() != y.length() ? x.length() - y.length() : x.compareTo(y));
        return a[a.length - k];
    }
}
