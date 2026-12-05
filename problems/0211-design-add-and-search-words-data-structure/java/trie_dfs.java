class WordDictionary {
    private static final class Node {
        final Node[] children = new Node[26];
        boolean isWord;
    }

    private final Node root = new Node();

    public WordDictionary() {
    }

    public void addWord(String word) {
        Node node = root;
        for (char c : word.toCharArray()) {
            if (node.children[c - 'a'] == null) {
                node.children[c - 'a'] = new Node();
            }
            node = node.children[c - 'a'];
        }
        node.isWord = true;
    }

    public boolean search(String word) {
        return match(word, 0, root);
    }

    /** Does word[pos..] match some word below `node`? */
    private boolean match(String word, int pos, Node node) {
        if (pos == word.length()) {
            return node.isWord;
        }
        char c = word.charAt(pos);
        if (c != '.') {
            Node child = node.children[c - 'a'];
            return child != null && match(word, pos + 1, child);
        }
        for (Node child : node.children) { // a dot: any existing child may continue the match
            if (child != null && match(word, pos + 1, child)) {
                return true;
            }
        }
        return false;
    }
}
