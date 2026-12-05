class Solution {
    public List<String> removeComments(String[] source) {
        String text = String.join("\n", source);
        // at each position the leftmost alternative that matches wins: a line comment up to the end of its
        // line, or a block comment up to the first closing marker (possibly across lines)
        String stripped = text.replaceAll("//.*|/\\*[\\s\\S]*?\\*/", "");
        List<String> res = new ArrayList<>();
        for (String line : stripped.split("\n")) {
            if (!line.isEmpty()) {
                res.add(line);
            }
        }
        return res;
    }
}
