class Solution {
    public String simplifyPath(String path) {
        StringBuilder out = new StringBuilder(); // the canonical path so far, without a trailing slash
        int n = path.length();
        int i = 0;
        while (i < n) {
            while (i < n && path.charAt(i) == '/') {
                i++; // skip a run of slashes
            }
            int start = i;
            while (i < n && path.charAt(i) != '/') {
                i++; // path[start..i-1] is one name
            }
            int len = i - start;
            if (len == 0 || (len == 1 && path.charAt(start) == '.')) {
                continue;
            }
            if (len == 2 && path.charAt(start) == '.' && path.charAt(start + 1) == '.') {
                int cut = out.lastIndexOf("/"); // remove the last "/name"
                out.setLength(Math.max(cut, 0));
            } else {
                out.append('/').append(path, start, i);
            }
        }
        return out.length() == 0 ? "/" : out.toString();
    }
}
