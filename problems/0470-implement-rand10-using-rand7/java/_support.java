/** Stand-in for LeetCode's hidden API: a uniform integer in 1..7. */
class SolBase {
    static final Random RNG = new Random();
    static long calls;

    public int rand7() {
        calls++;
        return RNG.nextInt(7) + 1;
    }
}
