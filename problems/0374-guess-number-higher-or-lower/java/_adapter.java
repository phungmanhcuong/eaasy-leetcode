class Adapter {
    /** args: [n, pick]. Returns the answer, or an error text when too many API calls were made. */
    static Object run(List<Object> args) {
        int n = (Integer) args.get(0);
        GuessGame.pick = (Integer) args.get(1);
        GuessGame.calls = 0;
        int res = new Solution().guessNumber(n);
        if (GuessGame.calls > 64) {
            return "too many calls to guess: " + GuessGame.calls;
        }
        return res;
    }
}
