_state = {"pick": 0, "calls": 0}


def guess(num: int) -> int:
    """Stand-in for LeetCode's hidden API. -1: the guess is higher than the pick; 1: lower; 0: equal."""
    _state["calls"] += 1
    return (_state["pick"] > num) - (_state["pick"] < num)
