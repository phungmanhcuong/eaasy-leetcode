class Codec {
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        write(root, sb);
        return sb.toString();
    }

    private void write(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,"); // the marker is what makes the shape recoverable
            return;
        }
        sb.append(node.val).append(',');
        write(node.left, sb);
        write(node.right, sb);
    }

    public TreeNode deserialize(String data) {
        String[] tokens = data.split(",");
        int[] pos = {0}; // shared read position
        return read(tokens, pos);
    }

    private TreeNode read(String[] tokens, int[] pos) {
        String token = tokens[pos[0]++];
        if (token.equals("#")) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = read(tokens, pos); // the left subtree's tokens come next ...
        node.right = read(tokens, pos); // ... and the right subtree's directly after them
        return node;
    }
}
