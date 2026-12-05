def run(args):
    """args: [n, first bad version]. Returns the answer, or an error text when too many API calls were made."""
    n, bad = args
    _state["bad"] = bad
    _state["calls"] = 0
    res = Solution().firstBadVersion(n)
    if _state["calls"] > 40:
        return f"too many calls to isBadVersion: {_state['calls']}"
    return res
