class Solution {
    public int firstUniqueFreq(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        Map<Integer, Integer> sameCount = new HashMap<>(); // count -> how many values have it
        for (int c : count.values()) {
            sameCount.merge(c, 1, Integer::sum);
        }
        for (int x : nums) {
            if (sameCount.get(count.get(x)) == 1) {
                return x; // no other value appears this often
            }
        }
        return -1;
    }
}
