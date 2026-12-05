class Solution {
    public List<Boolean> camelMatch(String[] queries, String pattern) {
        List<Boolean> res = new ArrayList<>();
        for (String query : queries) {
            res.add(matches(query, pattern));
        }
        return res;
    }

    private boolean matches(String query, String pattern) {
        int p = 0; // next pattern character to be found
        for (char c : query.toCharArray()) {
            if (p < pattern.length() && c == pattern.charAt(p)) {
                p++;
            } else if (Character.isUpperCase(c)) {
                return false; // only lowercase letters may be inserted
            }
        }
        return p == pattern.length();
    }
}
