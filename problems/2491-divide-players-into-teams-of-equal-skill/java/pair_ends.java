class Solution {
    public long dividePlayers(int[] skill) {
        int[] s = skill.clone();
        Arrays.sort(s);
        int n = s.length;
        int target = s[0] + s[n - 1]; // the weakest must team with the strongest
        long chemistry = 0;
        for (int i = 0, j = n - 1; i < j; i++, j--) {
            if (s[i] + s[j] != target) {
                return -1;
            }
            chemistry += (long) s[i] * s[j];
        }
        return chemistry;
    }
}
