class Solution {
    private String s;
    private int pos;

    public NestedInteger deserialize(String s) {
        this.s = s;
        pos = 0;
        return parse();
    }

    /** Parses one value (an integer or a whole list) starting at pos and leaves pos behind it. */
    private NestedInteger parse() {
        if (s.charAt(pos) != '[') {
            int start = pos;
            while (pos < s.length() && (s.charAt(pos) == '-' || Character.isDigit(s.charAt(pos)))) {
                pos++;
            }
            return new NestedInteger(Integer.parseInt(s.substring(start, pos)));
        }
        pos++; // '['
        NestedInteger list = new NestedInteger();
        while (s.charAt(pos) != ']') {
            list.add(parse());
            if (s.charAt(pos) == ',') {
                pos++;
            }
        }
        pos++; // ']'
        return list;
    }
}
