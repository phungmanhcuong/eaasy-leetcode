class Solution {
    private static class Node {
        final Node[] next = new Node[26];
        String word; // the word that ends here, if any
    }

    private String best = "";

    public String longestWord(String[] words) {
        Node root = new Node();
        for (String w : words) {
            Node node = root;
            for (char c : w.toCharArray()) {
                if (node.next[c - 'a'] == null) {
                    node.next[c - 'a'] = new Node();
                }
                node = node.next[c - 'a'];
            }
            node.word = w;
        }
        dfs(root);
        return best;
    }

    private void dfs(Node node) {
        for (Node child : node.next) { // letters in alphabetical order
            if (child == null || child.word == null) {
                continue; // the prefix ending here is not a word: nothing below can be built
            }
            if (child.word.length() > best.length()) {
                best = child.word; // strictly longer; equal lengths keep the earlier (smaller) word
            }
            dfs(child);
        }
    }
}
