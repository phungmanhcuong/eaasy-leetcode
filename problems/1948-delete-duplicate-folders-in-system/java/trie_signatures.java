class Solution {
    private static class Node {
        final TreeMap<String, Node> kids = new TreeMap<>(); // sorted by name
        String signature = "";
        boolean deleted = false;
    }

    private final Map<String, Integer> seen = new HashMap<>(); // signature -> how many folders have it

    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Node root = new Node();
        for (List<String> p : paths) {
            Node node = root;
            for (String name : p) {
                node = node.kids.computeIfAbsent(name, k -> new Node());
            }
        }
        sign(root);
        mark(root);
        List<List<String>> res = new ArrayList<>();
        collect(root, new ArrayList<>(), res);
        return res;
    }

    /** A folder's signature lists its children with their own signatures, in sorted order. */
    private String sign(Node node) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Node> e : node.kids.entrySet()) {
            sb.append(e.getKey()).append('(').append(sign(e.getValue())).append(')');
        }
        node.signature = sb.toString();
        if (!node.signature.isEmpty()) { // empty folders are never "identical" for this problem
            seen.merge(node.signature, 1, Integer::sum);
        }
        return node.signature;
    }

    private void mark(Node node) {
        for (Node kid : node.kids.values()) {
            if (!kid.signature.isEmpty() && seen.get(kid.signature) > 1) {
                kid.deleted = true; // it and everything inside it go
            } else {
                mark(kid);
            }
        }
    }

    private void collect(Node node, List<String> path, List<List<String>> res) {
        for (Map.Entry<String, Node> e : node.kids.entrySet()) {
            if (e.getValue().deleted) {
                continue;
            }
            path.add(e.getKey());
            res.add(new ArrayList<>(path));
            collect(e.getValue(), path, res);
            path.remove(path.size() - 1);
        }
    }
}
