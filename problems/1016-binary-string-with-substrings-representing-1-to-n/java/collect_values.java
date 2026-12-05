class Solution {
    public boolean queryString(String s, int n) {
        Set<Integer> found = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                continue; // a binary representation starts with 1
            }
            long value = 0;
            for (int j = i; j < s.length(); j++) {
                value = value * 2 + (s.charAt(j) - '0');
                if (value > n) {
                    break; // longer substrings from here are larger still
                }
                found.add((int) value);
            }
        }
        return found.size() == n; // n distinct values inside [1, n]: all of them
    }
}
