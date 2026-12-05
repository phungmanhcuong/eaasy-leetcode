def run(args):
    """args: [secret, words, allowed guesses]. "found" when the secret is guessed within the allowance."""
    secret, words, allowed = args
    master = Master(secret, words)
    Solution().findSecretWord(list(words), master)
    if master.calls_when_found < 0:
        return f"the secret word was not guessed ({master.calls} guesses)"
    if master.calls_when_found > allowed:
        return f"guessed at guess {master.calls_when_found}, allowed {allowed}"
    return "found"
