_state = {"bad": 0, "calls": 0}


def isBadVersion(version: int) -> bool:
    """Stand-in for LeetCode's hidden API: versions from `bad` on are bad."""
    _state["calls"] += 1
    return version >= _state["bad"]
