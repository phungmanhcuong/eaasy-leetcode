class Solution {
    public List<String> removeComments(String[] source) {
        List<String> res = new ArrayList<>();
        StringBuilder line = new StringBuilder(); // the output line being assembled
        boolean inBlock = false;
        for (String s : source) {
            int i = 0;
            int n = s.length();
            while (i < n) {
                if (inBlock) {
                    if (i + 1 < n && s.charAt(i) == '*' && s.charAt(i + 1) == '/') {
                        inBlock = false;
                        i += 2;
                    } else {
                        i++;
                    }
                } else if (i + 1 < n && s.charAt(i) == '/' && s.charAt(i + 1) == '*') {
                    inBlock = true;
                    i += 2; // skip both characters: the '*' must not be reused to close the comment
                } else if (i + 1 < n && s.charAt(i) == '/' && s.charAt(i + 1) == '/') {
                    break; // the rest of the line is a comment
                } else {
                    line.append(s.charAt(i++));
                }
            }
            // a line ends here unless a block comment is still open (then the next line continues it)
            if (!inBlock && line.length() > 0) {
                res.add(line.toString());
                line.setLength(0);
            }
        }
        return res;
    }
}
