class Solution {
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        int n = s.length();
        int[] opAt = new int[n]; // opAt[i]: the operation that matches at index i, or -1
        Arrays.fill(opAt, -1);
        for (int k = 0; k < indices.length; k++) {
            if (s.startsWith(sources[k], indices[k])) { // checked against the ORIGINAL string
                opAt[indices[k]] = k;
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < n) {
            if (opAt[i] >= 0) {
                sb.append(targets[opAt[i]]);
                i += sources[opAt[i]].length(); // skip the replaced part
            } else {
                sb.append(s.charAt(i++));
            }
        }
        return sb.toString();
    }
}
