class Solution {
    public int countPairs(List<List<Integer>> coordinates, int k) {
        Map<Long, Integer> seen = new HashMap<>(); // earlier points, packed into one number
        int pairs = 0;
        for (List<Integer> p : coordinates) {
            int x = p.get(0);
            int y = p.get(1);
            for (int a = 0; a <= k; a++) { // x part of the distance is a, y part is k - a
                long partner = ((long) (x ^ a) << 21) | (y ^ (k - a));
                pairs += seen.getOrDefault(partner, 0);
            }
            seen.merge(((long) x << 21) | y, 1, Integer::sum);
        }
        return pairs;
    }
}
