class Solution {
    public int[] prevPermOpt1(int[] arr) {
        int[] a = arr.clone();
        int n = a.length;
        int i = n - 2;
        while (i >= 0 && a[i] <= a[i + 1]) {
            i--; // the suffix from i + 1 is non-decreasing: it cannot be made smaller by itself
        }
        if (i < 0) {
            return a; // the whole array is non-decreasing: already the smallest arrangement
        }
        int j = n - 1;
        while (a[j] >= a[i]) {
            j--; // the largest value below a[i] is the last such element of the sorted suffix
        }
        while (a[j - 1] == a[j]) {
            j--; // among equal values take the leftmost: the larger a[i] then lands as far left as possible
        }
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        return a;
    }
}
