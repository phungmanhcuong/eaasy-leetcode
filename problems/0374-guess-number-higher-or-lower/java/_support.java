/** Stand-in for LeetCode's hidden API: compares the guess with the picked number. */
class GuessGame {
    static int pick;
    static int calls;

    /** -1: the guess is higher than the pick; 1: lower; 0: equal. */
    int guess(int num) {
        calls++;
        return Integer.compare(pick, num);
    }
}
