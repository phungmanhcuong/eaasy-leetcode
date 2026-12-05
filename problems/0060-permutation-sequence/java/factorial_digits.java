class Solution {
    public String getPermutation(int n, int k) {
        int[] fact = new int[n + 1];
        fact[0] = 1;
        List<Integer> digits = new ArrayList<>(); // the digits not used yet, in ascending order
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
            digits.add(i);
        }
        k--; // count from 0: the first permutation is number 0
        StringBuilder res = new StringBuilder();
        for (int left = n; left >= 1; left--) {
            int block = fact[left - 1]; // arrangements that share one first digit
            int idx = k / block; // how many whole blocks lie before the wanted one
            res.append(digits.remove(idx));
            k %= block; // position inside the chosen block
        }
        return res.toString();
    }
}
