class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> present = new HashSet<>();
        for (int x : nums) {
            present.add(x);
        }
        for (int x : nums) {
            int r = 0;
            for (int v = x; v > 0; v /= 10) {
                r = r * 10 + v % 10; // digits backwards; leading zeros vanish
            }
            if (!present.contains(r)) {
                return x;
            }
        }
        return -1;
    }
}
