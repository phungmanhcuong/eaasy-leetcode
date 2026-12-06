def prefix_function(s: str) -> list:
    """pi[i] = length of the longest proper prefix of s[:i + 1] that is also its suffix."""
    pi = [0] * len(s)
    for i in range(1, len(s)):
        k = pi[i - 1]
        while k and s[i] != s[k]:
            k = pi[k - 1]  # fall back to the next shorter border
        if s[i] == s[k]:
            k += 1
        pi[i] = k
    return pi


def find_all(text: str, pattern: str) -> list:
    """Start indexes of every match of pattern in text, in O(len(text) + len(pattern))."""
    if not pattern:
        return list(range(len(text) + 1))
    pi = prefix_function(pattern + "\0" + text)  # "\0" never matches, so borders stay inside the pattern
    m = len(pattern)
    return [i - 2 * m for i in range(len(pi)) if pi[i] == m]


def z_function(s: str) -> list:
    """z[i] = length of the longest common prefix of s and s[i:] (z[0] = len(s))."""
    n = len(s)
    z = [0] * n
    if n:
        z[0] = n
    l = r = 0
    for i in range(1, n):
        if i < r:
            z[i] = min(r - i, z[i - l])  # reuse what the box [l, r) already matched
        while i + z[i] < n and s[z[i]] == s[i + z[i]]:
            z[i] += 1
        if i + z[i] > r:
            l, r = i, i + z[i]
    return z
