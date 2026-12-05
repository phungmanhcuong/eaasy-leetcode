class Solution {
    private static class Node {
        Node[] next = new Node[26];
        List<String> top = new ArrayList<>(); // the three smallest products below this node
    }

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        String[] sorted = products.clone();
        Arrays.sort(sorted); // inserting in sorted order keeps each node's list sorted
        Node root = new Node();
        for (String p : sorted) {
            Node node = root;
            for (char c : p.toCharArray()) {
                if (node.next[c - 'a'] == null) {
                    node.next[c - 'a'] = new Node();
                }
                node = node.next[c - 'a'];
                if (node.top.size() < 3) {
                    node.top.add(p);
                }
            }
        }
        List<List<String>> res = new ArrayList<>();
        Node node = root;
        for (char c : searchWord.toCharArray()) {
            node = node == null ? null : node.next[c - 'a'];
            res.add(node == null ? new ArrayList<>() : node.top);
        }
        return res;
    }
}
