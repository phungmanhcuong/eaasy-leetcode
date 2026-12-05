class Solution {
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        Integer[] order = new Integer[indices.length];
        for (int k = 0; k < order.length; k++) {
            order[k] = k;
        }
        Arrays.sort(order, (a, b) -> indices[b] - indices[a]); // rightmost operation first
        StringBuilder sb = new StringBuilder(s);
        for (int k : order) {
            int i = indices[k];
            // everything at and after i that belongs to this operation is still original text
            if (s.startsWith(sources[k], i)) {
                sb.replace(i, i + sources[k].length(), targets[k]);
            }
        }
        return sb.toString();
    }
}
