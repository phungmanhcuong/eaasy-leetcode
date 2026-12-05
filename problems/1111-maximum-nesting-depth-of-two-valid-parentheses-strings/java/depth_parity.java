class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int[] res = new int[seq.length()];
        int depth = 0;
        for (int i = 0; i < seq.length(); i++) {
            if (seq.charAt(i) == '(') {
                depth++;
                res[i] = depth % 2; // the depth of this pair decides its group
            } else {
                res[i] = depth % 2; // the same value as its opening partner
                depth--;
            }
        }
        return res;
    }
}
