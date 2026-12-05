class Solution {
    public int findSubstringInWraproundString(String s) {
        Set<String> found = new HashSet<>();
        for (int start = 0; start < s.length(); start++) {
            for (int end = start; end < s.length(); end++) {
                if (end > start && (s.charAt(end) - s.charAt(end - 1) + 26) % 26 != 1) {
                    break; // the run from `start` ends here
                }
                found.add(s.substring(start, end + 1));
            }
        }
        return found.size();
    }
}
