class Adapter {
    /**
     * args: [tree 1, tree 2], each in nested form: a leaf is 0 or 1, an inner node is
     * [topLeft, topRight, bottomLeft, bottomRight]. Returns the result in the same form.
     */
    static Object run(List<Object> args) {
        Node res = new Solution().intersect(build(args.get(0)), build(args.get(1)));
        return nested(res);
    }

    static Node build(Object o) {
        if (o instanceof List) {
            List<?> kids = (List<?>) o;
            return new Node(false, false, build(kids.get(0)), build(kids.get(1)), build(kids.get(2)), build(kids.get(3)));
        }
        return new Node(((Number) o).intValue() == 1, true);
    }

    static Object nested(Node node) {
        if (node == null) {
            return "null node";
        }
        if (node.isLeaf) {
            return node.val ? 1 : 0;
        }
        List<Object> out = new ArrayList<>();
        out.add(nested(node.topLeft));
        out.add(nested(node.topRight));
        out.add(nested(node.bottomLeft));
        out.add(nested(node.bottomRight));
        return out;
    }
}
