class Solution {
    private static class Node {
        final Node[] next = new Node[26];
        boolean isRoot; // a dictionary root ends here
    }

    public String replaceWords(List<String> dictionary, String sentence) {
        Node trie = new Node();
        for (String root : dictionary) {
            Node node = trie;
            for (char c : root.toCharArray()) {
                if (node.next[c - 'a'] == null) {
                    node.next[c - 'a'] = new Node();
                }
                node = node.next[c - 'a'];
            }
            node.isRoot = true;
        }
        StringBuilder sb = new StringBuilder();
        for (String word : sentence.split(" ")) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            Node node = trie;
            int end = -1; // length of the shortest root that is a prefix of the word
            for (int i = 0; i < word.length(); i++) {
                node = node.next[word.charAt(i) - 'a'];
                if (node == null) {
                    break; // no root continues this way
                }
                if (node.isRoot) {
                    end = i + 1;
                    break; // the first root met is the shortest
                }
            }
            sb.append(end < 0 ? word : word.substring(0, end));
        }
        return sb.toString();
    }
}
