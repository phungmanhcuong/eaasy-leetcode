class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> need = new HashMap<>();
        for (int k = 0; k < t.length(); k++) {
            char c = t.charAt(k); // read t without copying it
            need.merge(c, 1, Integer::sum);
        }
        // only positions whose letter occurs in t can be the ends of a best window
        List<Integer> pos = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (need.containsKey(s.charAt(i))) {
                pos.add(i);
            }
        }
        Map<Character, Integer> have = new HashMap<>();
        int satisfied = 0; // distinct letters whose required count is reached
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;
        int left = 0;
        for (int right = 0; right < pos.size(); right++) {
            char c = s.charAt(pos.get(right));
            if (have.merge(c, 1, Integer::sum).equals(need.get(c))) {
                satisfied++;
            }
            while (satisfied == need.size()) {
                int start = pos.get(left);
                int len = pos.get(right) - start + 1;
                if (len < bestLen) {
                    bestLen = len;
                    bestStart = start;
                }
                char out = s.charAt(start);
                if (have.merge(out, -1, Integer::sum) < need.get(out)) {
                    satisfied--;
                }
                left++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
