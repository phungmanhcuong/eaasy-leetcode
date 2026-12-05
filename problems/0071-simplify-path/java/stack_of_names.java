class Solution {
    public String simplifyPath(String path) {
        Deque<String> names = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) {
                continue; // "//" and "/./" change nothing
            }
            if (part.equals("..")) {
                names.pollLast(); // go up one level; at the root there is nothing to remove
            } else {
                names.addLast(part);
            }
        }
        return "/" + String.join("/", names);
    }
}
