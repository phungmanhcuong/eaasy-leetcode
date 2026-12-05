class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> res = new ArrayList<>();
        for (int q = 0; q < l.length; q++) {
            int[] piece = Arrays.copyOfRange(nums, l[q], r[q] + 1);
            Arrays.sort(piece);
            boolean ok = true;
            for (int i = 2; i < piece.length && ok; i++) {
                ok = piece[i] - piece[i - 1] == piece[1] - piece[0]; // every gap the same
            }
            res.add(ok);
        }
        return res;
    }
}
