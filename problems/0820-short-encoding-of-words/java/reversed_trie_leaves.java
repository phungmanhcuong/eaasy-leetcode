class Solution {
    private static class Node {
        final Node[] next = new Node[26];
        int children = 0;
    }

    public int minimumLengthEncoding(String[] words) {
        Node root = new Node();
        Map<Node, Integer> endOf = new HashMap<>(); // node where a (distinct) word ends -> the word's length
        for (String w : words) {
            Node node = root;
            for (int i = w.length() - 1; i >= 0; i--) { // insert the word backwards: suffixes become prefixes
                int c = w.charAt(i) - 'a';
                if (node.next[c] == null) {
                    node.next[c] = new Node();
                    node.children++;
                }
                node = node.next[c];
            }
            endOf.put(node, w.length());
        }
        int length = 0;
        for (Map.Entry<Node, Integer> e : endOf.entrySet()) {
            if (e.getKey().children == 0) { // a leaf: no other word extends it to the left
                length += e.getValue() + 1;
            }
        }
        return length;
    }
}
