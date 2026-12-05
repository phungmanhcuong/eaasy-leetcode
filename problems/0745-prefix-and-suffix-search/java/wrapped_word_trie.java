class WordFilter {
    private static class Node {
        final Node[] next = new Node[27]; // 'a'..'z' and the separator '{' (the character after 'z')
        int index = -1; // largest word index among the strings passing through this node
    }

    private final Node root = new Node();

    public WordFilter(String[] words) {
        for (int index = 0; index < words.length; index++) {
            String w = words[index];
            for (int s = 0; s <= w.length(); s++) { // every suffix, including the empty one
                String wrapped = w.substring(s) + "{" + w;
                Node node = root;
                for (char c : wrapped.toCharArray()) {
                    if (node.next[c - 'a'] == null) {
                        node.next[c - 'a'] = new Node();
                    }
                    node = node.next[c - 'a'];
                    node.index = index; // words arrive in increasing index order
                }
            }
        }
    }

    public int f(String pref, String suff) {
        Node node = root;
        for (char c : (suff + "{" + pref).toCharArray()) {
            node = node.next[c - 'a'];
            if (node == null) {
                return -1;
            }
        }
        return node.index;
    }
}
