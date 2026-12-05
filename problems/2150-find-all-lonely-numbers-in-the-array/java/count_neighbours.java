class Solution {
    public List<Integer> findLonely(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int x = e.getKey();
            if (e.getValue() == 1 && !count.containsKey(x - 1) && !count.containsKey(x + 1)) {
                res.add(x);
            }
        }
        return res;
    }
}
