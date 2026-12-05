class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> res = new ArrayList<>();
        for (String w : words) {
            StringBuilder piece = new StringBuilder();
            for (char c : (w + separator).toCharArray()) { // an extra separator closes the last piece
                if (c == separator) {
                    if (piece.length() > 0) {
                        res.add(piece.toString()); // keep only non-empty pieces
                    }
                    piece.setLength(0);
                } else {
                    piece.append(c);
                }
            }
        }
        return res;
    }
}
