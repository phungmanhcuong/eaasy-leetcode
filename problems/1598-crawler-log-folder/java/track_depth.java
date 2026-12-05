class Solution {
    public int minOperations(String[] logs) {
        int depth = 0;
        for (String log : logs) {
            if (log.equals("../")) {
                depth = Math.max(0, depth - 1); // cannot go above the main folder
            } else if (!log.equals("./")) {
                depth++; // into a child folder
            }
        }
        return depth; // one "../" per level brings us back
    }
}
