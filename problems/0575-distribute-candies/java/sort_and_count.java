class Solution {
    public int distributeCandies(int[] candyType) {
        int[] a = candyType.clone();
        Arrays.sort(a);
        int types = 1;
        for (int i = 1; i < a.length && types < a.length / 2; i++) {
            if (a[i] != a[i - 1]) {
                types++; // a new type begins
            }
        }
        return Math.min(types, a.length / 2);
    }
}
