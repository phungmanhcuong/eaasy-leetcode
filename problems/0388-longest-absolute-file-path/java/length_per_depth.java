class Solution {
    public int lengthLongestPath(String input) {
        // lengthAt[d]: length of the path down to the current entry at depth d, including a trailing '/'
        int[] lengthAt = new int[input.length() + 2];
        int best = 0;
        for (String line : input.split("\n")) {
            int depth = line.lastIndexOf('\t') + 1; // number of leading tabs
            int nameLength = line.length() - depth;
            if (line.indexOf('.') >= 0) {
                best = Math.max(best, lengthAt[depth] + nameLength); // a file: the path ends here
            } else {
                lengthAt[depth + 1] = lengthAt[depth] + nameLength + 1; // a directory: its children add after "name/"
            }
        }
        return best;
    }
}
