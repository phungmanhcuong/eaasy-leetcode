class Solution {
    private static final class Node {
        final Node[] children = new Node[26];
        String word; // set at the node where a word ends; cleared once the word is found
        int live; // number of words below this node that are still to be found
    }

    private char[][] board;
    private final List<String> res = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {
        this.board = board;
        Node root = new Node();
        for (String w : words) {
            Node node = root;
            node.live++;
            for (char c : w.toCharArray()) {
                if (node.children[c - 'a'] == null) {
                    node.children[c - 'a'] = new Node();
                }
                node = node.children[c - 'a'];
                node.live++;
            }
            node.word = w;
        }
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                search(r, c, root);
            }
        }
        return res;
    }

    /** Steps onto cell (r, c) from trie node `parent`; returns how many words were found below. */
    private int search(int r, int c, Node parent) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] == '#') {
            return 0;
        }
        char ch = board[r][c];
        Node node = parent.children[ch - 'a'];
        if (node == null || node.live == 0) {
            return 0; // no remaining word continues with this letter
        }
        int found = 0;
        if (node.word != null) {
            res.add(node.word);
            node.word = null; // report each word once
            found++;
        }
        board[r][c] = '#'; // mark the cell as used on the current path
        found += search(r + 1, c, node);
        found += search(r - 1, c, node);
        found += search(r, c + 1, node);
        found += search(r, c - 1, node);
        board[r][c] = ch;
        node.live -= found; // branches whose words are all found will not be entered again
        return found;
    }
}
