class Adapter {
    /** args: [function id, z]. */
    static Object run(List<Object> args) {
        int id = ((Number) args.get(0)).intValue();
        int z = ((Number) args.get(1)).intValue();
        return new Solution().findSolution(new CustomFunction(id), z);
    }
}
