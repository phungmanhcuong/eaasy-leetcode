class Adapter {
    /** args: [values of the underlying iterator, operations]. Returns the result of every operation. */
    static Object run(List<Object> args) {
        List<Integer> nums = new ArrayList<>();
        for (Object o : (List<?>) args.get(0)) {
            nums.add(((Number) o).intValue());
        }
        PeekingIterator it = new PeekingIterator(nums.iterator());
        List<Object> out = new ArrayList<>();
        for (Object op : (List<?>) args.get(1)) {
            switch ((String) op) {
                case "next":
                    out.add(it.next());
                    break;
                case "peek":
                    out.add(it.peek());
                    break;
                default:
                    out.add(it.hasNext());
            }
        }
        return out;
    }
}
