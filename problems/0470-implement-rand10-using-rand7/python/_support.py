_state = {"calls": 0}


def rand7() -> int:
    """Stand-in for LeetCode's hidden API: a uniform integer in 1..7."""
    _state["calls"] += 1
    return random.randint(1, 7)
