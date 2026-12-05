class Adapter {
    /** args: [secret, words, allowed guesses]. "found" when the secret is guessed within the allowance. */
    static Object run(List<Object> args) {
        String secret = (String) args.get(0);
        List<?> list = (List<?>) args.get(1);
        String[] words = new String[list.size()];
        for (int i = 0; i < words.length; i++) {
            words[i] = (String) list.get(i);
        }
        int allowed = ((Number) args.get(2)).intValue();
        Master master = new Master(secret, words);
        new Solution().findSecretWord(words.clone(), master);
        if (master.callsWhenFound < 0) {
            return "the secret word was not guessed (" + master.calls + " guesses)";
        }
        if (master.callsWhenFound > allowed) {
            return "guessed at guess " + master.callsWhenFound + ", allowed " + allowed;
        }
        return "found";
    }
}
