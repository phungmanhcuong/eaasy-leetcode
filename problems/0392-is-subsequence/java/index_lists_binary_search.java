class Solution {
    public boolean isSubsequence(String s, String t) {
        // positions[c]: increasing list of the indices where letter c occurs in t (built once per t)
        List<List<Integer>> positions = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            positions.add(new ArrayList<>());
        }
        for (int j = 0; j < t.length(); j++) {
            positions.get(t.charAt(j) - 'a').add(j);
        }
        int from = 0; // the next match must be at an index >= from
        for (int i = 0; i < s.length(); i++) {
            List<Integer> list = positions.get(s.charAt(i) - 'a');
            int lo = 0;
            int hi = list.size(); // first position in the list that is >= from
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (list.get(mid) < from) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (lo == list.size()) {
                return false; // the letter does not occur again
            }
            from = list.get(lo) + 1;
        }
        return true;
    }
}
