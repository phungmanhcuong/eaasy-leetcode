class Adapter {
    /** args: [mountain array, target]. Returns the index found, or a message if more than 100 calls to get were made. */
    static Object run(List<Object> args) {
        List<?> list = (List<?>) args.get(0);
        int[] values = new int[list.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = ((Number) list.get(i)).intValue();
        }
        int target = ((Number) args.get(1)).intValue();
        MountainArray mountain = new MountainArray(values);
        int index = new Solution().findInMountainArray(target, mountain);
        if (mountain.calls > 100) {
            return "too many calls to get: " + mountain.calls;
        }
        return index;
    }
}
