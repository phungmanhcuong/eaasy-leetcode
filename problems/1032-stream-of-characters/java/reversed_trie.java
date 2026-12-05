class StreamChecker {
    private static class Node {
        Node[] next = new Node[26];
        boolean wordEnds; // a word (read backwards) ends at this node
    }

    private final Node root = new Node();
    private final StringBuilder stream = new StringBuilder();
    private int longest = 0;

    public StreamChecker(String[] words) {
        for (String word : words) {
            longest = Math.max(longest, word.length());
            Node node = root;
            for (int i = word.length() - 1; i >= 0; i--) { // insert the word reversed
                int c = word.charAt(i) - 'a';
                if (node.next[c] == null) {
                    node.next[c] = new Node();
                }
                node = node.next[c];
            }
            node.wordEnds = true;
        }
    }

    public boolean query(char letter) {
        stream.append(letter);
        Node node = root;
        // walk the stream backwards: a suffix of the stream is a prefix of the reversed stream
        for (int i = stream.length() - 1; i >= 0 && i >= stream.length() - longest; i--) {
            node = node.next[stream.charAt(i) - 'a'];
            if (node == null) {
                return false;
            }
            if (node.wordEnds) {
                return true;
            }
        }
        return false;
    }
}
