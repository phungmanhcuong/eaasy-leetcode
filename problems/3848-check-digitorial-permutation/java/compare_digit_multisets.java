class Solution {
    public boolean isDigitorialPermutation(int n) {
        int[] fact = new int[10];
        fact[0] = 1;
        for (int d = 1; d < 10; d++) {
            fact[d] = fact[d - 1] * d;
        }
        long sum = 0; // the same for every reordering of n
        for (char c : String.valueOf(n).toCharArray()) {
            sum += fact[c - '0'];
        }
        char[] a = String.valueOf(n).toCharArray();
        char[] b = String.valueOf(sum).toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b); // sum must itself be a reordering of n
    }
}
