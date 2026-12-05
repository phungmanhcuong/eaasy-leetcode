class Adapter {
    /** args: [serialised text]. Returns the parsed structure as plain integers and lists. */
    static Object run(List<Object> args) {
        return plain(new Solution().deserialize((String) args.get(0)));
    }

    private static Object plain(NestedInteger ni) {
        if (ni.isInteger()) {
            return ni.getInteger();
        }
        List<Object> out = new ArrayList<>();
        for (NestedInteger e : ni.getList()) {
            out.add(plain(e));
        }
        return out;
    }
}
