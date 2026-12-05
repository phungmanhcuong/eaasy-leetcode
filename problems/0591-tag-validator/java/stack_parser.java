class Solution {
    public boolean isValid(String code) {
        Deque<String> open = new ArrayDeque<>(); // names of the tags that are open
        int n = code.length();
        int i = 0;
        while (i < n) {
            if (i > 0 && open.isEmpty()) {
                return false; // the root tag has been closed, yet text follows
            }
            if (code.startsWith("<![CDATA[", i)) {
                if (open.isEmpty()) {
                    return false; // CDATA must be inside a tag
                }
                int end = code.indexOf("]]>", i + 9);
                if (end < 0) {
                    return false;
                }
                i = end + 3; // everything inside is plain text
            } else if (code.startsWith("</", i)) {
                int end = code.indexOf('>', i + 2);
                if (end < 0) {
                    return false;
                }
                String name = code.substring(i + 2, end);
                if (open.isEmpty() || !open.pop().equals(name)) {
                    return false; // must close the innermost open tag
                }
                i = end + 1;
            } else if (code.charAt(i) == '<') {
                int end = code.indexOf('>', i + 1);
                if (end < 0) {
                    return false;
                }
                String name = code.substring(i + 1, end);
                if (!validName(name)) {
                    return false;
                }
                open.push(name);
                i = end + 1;
            } else {
                if (open.isEmpty()) {
                    return false; // plain text before the root tag
                }
                i++;
            }
        }
        return open.isEmpty();
    }

    private boolean validName(String name) {
        if (name.isEmpty() || name.length() > 9) {
            return false;
        }
        for (char c : name.toCharArray()) {
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }
        return true;
    }
}
