class Solution {
    public String entityParser(String text) {
        String[][] entities = {
            {"&quot;", "\""}, {"&apos;", "'"}, {"&amp;", "&"}, {"&gt;", ">"}, {"&lt;", "<"}, {"&frasl;", "/"}
        };
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            boolean replaced = false;
            if (text.charAt(i) == '&') {
                for (String[] e : entities) {
                    if (text.startsWith(e[0], i)) {
                        sb.append(e[1]);
                        i += e[0].length(); // continue after the entity: the result is not parsed again
                        replaced = true;
                        break;
                    }
                }
            }
            if (!replaced) {
                sb.append(text.charAt(i++));
            }
        }
        return sb.toString();
    }
}
