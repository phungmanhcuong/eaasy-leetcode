class Solution {
    public String reorderSpaces(String text) {
        int spaces = 0;
        for (char c : text.toCharArray()) {
            if (c == ' ') {
                spaces++;
            }
        }
        String[] words = text.trim().split("\\s+");
        int gaps = words.length - 1;
        int between = gaps == 0 ? 0 : spaces / gaps; // as many as possible, the same in every gap
        int extra = spaces - between * gaps; // what is left goes at the end
        return String.join(" ".repeat(between), words) + " ".repeat(extra);
    }
}
