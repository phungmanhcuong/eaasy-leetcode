class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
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
                if (size == 0 || res[size - 1] != a[i]) {
                    res[size++] = a[i]; // a common value, recorded once
                }
                i++;
                j++;
            }
        }
        return Arrays.copyOf(res, size);
    }
}
