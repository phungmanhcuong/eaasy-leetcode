class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] a = nums1.clone();
        int[] b = nums2.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        int[] res = new int[Math.min(a.length, b.length)];
        int size = 0;
        int i = 0;
        int j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++;
            } else if (a[i] > b[j]) {
                j++;
            } else {
                res[size++] = a[i]; // one copy from each side is used up
                i++;
                j++;
            }
        }
        return Arrays.copyOf(res, size);
    }
}
