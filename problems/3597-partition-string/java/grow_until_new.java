class Solution {
    public List<String> partitionString(String s) {
        Set<String> seen = new HashSet<>();
        List<String> res = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        for (char c : s.toCharArray()) {
            cur.append(c);
            String piece = cur.toString();
            if (seen.add(piece)) { // a new piece: keep it and start again
                res.add(piece);
                cur.setLength(0);
            }
        }
        return res; // a leftover piece that was seen before is dropped
    }
}
