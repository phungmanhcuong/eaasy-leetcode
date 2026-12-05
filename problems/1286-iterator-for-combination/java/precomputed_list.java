class CombinationIterator {
    private final List<String> all = new ArrayList<>();
    private int pos = 0;

    public CombinationIterator(String characters, int combinationLength) {
        build(characters, combinationLength, 0, new StringBuilder());
    }

    private void build(String chars, int k, int start, StringBuilder cur) {
        if (cur.length() == k) {
            all.add(cur.toString()); // generated in lexicographic order
            return;
        }
        for (int i = start; i < chars.length(); i++) {
            cur.append(chars.charAt(i));
            build(chars, k, i + 1, cur);
            cur.deleteCharAt(cur.length() - 1);
        }
    }

    public String next() {
        return all.get(pos++);
    }

    public boolean hasNext() {
        return pos < all.size();
    }
}
