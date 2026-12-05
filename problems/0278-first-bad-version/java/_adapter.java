class Adapter {
    /** args: [n, first bad version]. Returns the answer, or an error text when too many API calls were made. */
    static Object run(List<Object> args) {
        int n = (Integer) args.get(0);
        VersionControl.bad = (Integer) args.get(1);
        VersionControl.calls = 0;
        int res = new Solution().firstBadVersion(n);
        if (VersionControl.calls > 40) {
            return "too many calls to isBadVersion: " + VersionControl.calls;
        }
        return res;
    }
}
