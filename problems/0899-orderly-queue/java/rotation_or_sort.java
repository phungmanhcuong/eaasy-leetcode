class Solution {
    public String orderlyQueue(String s, int k) {
        if (k >= 2) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars); // with two movable letters every arrangement can be reached
            return new String(chars);
        }
        String best = s;
        String doubled = s + s;
        for (int i = 1; i < s.length(); i++) {
            String rotation = doubled.substring(i, i + s.length()); // k = 1 only rotates
            if (rotation.compareTo(best) < 0) {
                best = rotation;
            }
        }
        return best;
    }
}
