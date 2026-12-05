class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        List<List<Integer>> positions = new ArrayList<>(); // positions[c]: increasing indices of letter c in s
        for (int i = 0; i < 26; i++) {
            positions.add(new ArrayList<>());
        }
        for (int i = 0; i < s.length(); i++) {
            positions.get(s.charAt(i) - 'a').add(i);
        }
        int matched = 0;
        for (String word : words) {
            int from = 0; // the next letter must be found at an index >= from
            boolean ok = true;
            for (char c : word.toCharArray()) {
                List<Integer> list = positions.get(c - 'a');
                int idx = Collections.binarySearch(list, from);
                if (idx < 0) {
                    idx = -idx - 1; // first position >= from
                }
                if (idx == list.size()) {
                    ok = false;
                    break;
                }
                from = list.get(idx) + 1;
            }
            if (ok) {
                matched++;
            }
        }
        return matched;
    }
}
