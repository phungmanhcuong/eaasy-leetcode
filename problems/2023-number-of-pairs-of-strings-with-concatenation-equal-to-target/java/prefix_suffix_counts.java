class Solution {
    public int numOfPairs(String[] nums, String target) {
        Map<String, Integer> count = new HashMap<>();
        for (String s : nums) {
            count.merge(s, 1, Integer::sum);
        }
        int pairs = 0;
        for (int cut = 1; cut < target.length(); cut++) {
            String a = target.substring(0, cut);
            String b = target.substring(cut);
            int ca = count.getOrDefault(a, 0);
            int cb = count.getOrDefault(b, 0);
            // ordered pairs of different positions: if a and b are the same text, a string cannot pair with itself
            pairs += a.equals(b) ? ca * (ca - 1) : ca * cb;
        }
        return pairs;
    }
}
