class Solution {
    public boolean isSubstringPresent(String s) {
        Set<String> pairs = new HashSet<>();
        for (int i = 0; i + 1 < s.length(); i++) {
            pairs.add(s.substring(i, i + 2));
        }
        for (int i = 0; i + 1 < s.length(); i++) {
            String backwards = "" + s.charAt(i + 1) + s.charAt(i);
            if (pairs.contains(backwards)) {
                return true; // this piece also appears in the reversed string
            }
        }
        return false;
    }
}
