class Adapter {
    /** args: [nested list]. Returns the integers in the order the iterator produces them. */
    static Object run(List<Object> args) {
        List<NestedInteger> nested = new ArrayList<>();
        for (Object o : (List<?>) args.get(0)) {
            nested.add(build(o));
        }
        NestedIterator it = new NestedIterator(nested);
        List<Object> out = new ArrayList<>();
        // hasNext is called twice on purpose: it must not skip elements when called repeatedly
        while (it.hasNext() && it.hasNext()) {
            out.add(it.next());
            if (out.size() > 100000) {
                return "the iterator does not end";
            }
        }
        return out;
    }

    private static NestedInteger build(Object o) {
        if (o instanceof List) {
            NestedInteger ni = new NestedInteger();
            for (Object e : (List<?>) o) {
                ni.add(build(e));
            }
            return ni;
        }
        return new NestedInteger(((Number) o).intValue());
    }
}
