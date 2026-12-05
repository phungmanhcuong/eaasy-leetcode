class Codec {
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        write(root, sb);
        return sb.toString();
    }

    private void write(TreeNode node, StringBuilder sb) {
        if (node == null) {
            return; // no marker: the ordering of the keys will restore the shape
        }
        if (sb.length() > 0) {
            sb.append(',');
        }
        sb.append(node.val);
        write(node.left, sb);
        write(node.right, sb);
    }

    private int[] values;
    private int pos;

    public TreeNode deserialize(String data) {
        if (data.isEmpty()) {
            return null;
        }
        String[] tokens = data.split(",");
        values = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            values[i] = Integer.parseInt(tokens[i]);
        }
        pos = 0;
        return build(Long.MIN_VALUE, Long.MAX_VALUE);
    }

    /** Builds the subtree whose keys lie strictly between low and high, consuming values from pos. */
    private TreeNode build(long low, long high) {
        if (pos == values.length || values[pos] <= low || values[pos] >= high) {
            return null; // the next value does not belong to this subtree
        }
        TreeNode node = new TreeNode(values[pos++]);
        node.left = build(low, node.val);
        node.right = build(node.val, high);
        return node;
    }
}
