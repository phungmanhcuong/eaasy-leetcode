class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        int[] a = arr.clone();
        List<Integer> flips = new ArrayList<>();
        for (int size = a.length; size > 1; size--) {
            int at = 0;
            while (a[at] != size) {
                at++; // the values are 1..n: the largest unsorted value is `size`
            }
            if (at == size - 1) {
                continue; // already in place
            }
            if (at > 0) {
                flip(a, at + 1); // bring it to the front
                flips.add(at + 1);
            }
            flip(a, size); // send it to position size - 1
            flips.add(size);
        }
        return flips;
    }

    private void flip(int[] a, int k) {
        for (int i = 0, j = k - 1; i < j; i++, j--) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }
}
