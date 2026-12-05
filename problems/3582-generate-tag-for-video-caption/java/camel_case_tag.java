class Solution {
    public String generateTag(String caption) {
        StringBuilder sb = new StringBuilder("#");
        boolean first = true;
        for (String word : caption.trim().split("\\s+")) {
            if (word.isEmpty()) {
                continue;
            }
            String lower = word.toLowerCase();
            if (first) {
                sb.append(lower); // the first word stays lowercase
                first = false;
            } else {
                sb.append(Character.toUpperCase(lower.charAt(0))).append(lower.substring(1));
            }
        }
        StringBuilder tag = new StringBuilder("#");
        for (int i = 1; i < sb.length() && tag.length() < 100; i++) {
            char c = sb.charAt(i);
            if (Character.isLetter(c)) { // only letters stay
                tag.append(c);
            }
        }
        return tag.toString();
    }
}
