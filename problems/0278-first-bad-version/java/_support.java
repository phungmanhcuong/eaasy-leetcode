/** Stand-in for LeetCode's hidden API: versions from `bad` on are bad. */
class VersionControl {
    static int bad;
    static int calls;

    boolean isBadVersion(int version) {
        calls++;
        return version >= bad;
    }
}
