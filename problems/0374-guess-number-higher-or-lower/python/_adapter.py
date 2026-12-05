def run(args):
    """args: [n, pick]. Returns the answer, or an error text when too many API calls were made."""
    n, pick = args
    _state["pick"] = pick
    _state["calls"] = 0
    res = Solution().guessNumber(n)
    if _state["calls"] > 64:
        return f"too many calls to guess: {_state['calls']}"
    return res
