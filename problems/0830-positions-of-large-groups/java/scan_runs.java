class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> res = new ArrayList<>();
        int start = 0; // first index of the current run
        for (int i = 0; i < s.length(); i++) {
            if (i == s.length() - 1 || s.charAt(i) != s.charAt(i + 1)) { // the run ends at i
                if (i - start + 1 >= 3) {
                    res.add(List.of(start, i));
                }
                start = i + 1;
            }
        }
        return res;
    }
}
