class Solution {
    public String rearrangeString(String s, char x, char y) {
        StringBuilder ys = new StringBuilder();
        StringBuilder rest = new StringBuilder();
        StringBuilder xs = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == y) {
                ys.append(c);
            } else if (c == x) {
                xs.append(c);
            } else {
                rest.append(c);
            }
        }
        return ys.toString() + rest + xs; // every y comes before every x
    }
}
