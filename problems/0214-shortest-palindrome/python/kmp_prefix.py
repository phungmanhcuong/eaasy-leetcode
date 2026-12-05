class Solution:
    def shortestPalindrome(self, s: str) -> str:
        rev = s[::-1]
        t = s + "#" + rev  # '#' does not occur in s, so a border cannot cross it
        fail = [0] * len(t)  # fail[i]: longest proper prefix of t[:i + 1] that is also its suffix
        k = 0
        for i in range(1, len(t)):
            while k and t[i] != t[k]:
                k = fail[k - 1]
            if t[i] == t[k]:
                k += 1
            fail[i] = k
        keep = fail[-1]  # length of the longest palindromic prefix of s
        return rev[:len(s) - keep] + s  # mirror the rest in front
