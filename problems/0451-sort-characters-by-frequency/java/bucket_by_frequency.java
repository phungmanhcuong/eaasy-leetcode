class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> count = new HashMap<>();
        for (char c : s.toCharArray()) {
            count.merge(c, 1, Integer::sum);
        }
        // bucket[f]: the characters that occur exactly f times; a frequency is at most the length of s
        List<Character>[] bucket = new List[s.length() + 1];
        for (Map.Entry<Character, Integer> e : count.entrySet()) {
            int f = e.getValue();
            if (bucket[f] == null) {
                bucket[f] = new ArrayList<>();
            }
            bucket[f].add(e.getKey());
        }
        StringBuilder sb = new StringBuilder(s.length());
        for (int f = s.length(); f >= 1; f--) {
            if (bucket[f] != null) {
                for (char c : bucket[f]) {
                    for (int k = 0; k < f; k++) {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
}
