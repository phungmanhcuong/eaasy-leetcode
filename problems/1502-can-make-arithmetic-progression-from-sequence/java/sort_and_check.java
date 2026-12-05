class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        for (int i = 2; i < a.length; i++) {
            if (a[i] - a[i - 1] != a[1] - a[0]) {
                return false; // a gap that differs from the first one
            }
        }
        return true;
    }
}
