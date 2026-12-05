class Solution:
    def strongPasswordCheckerII(self, password: str) -> bool:
        p = password
        return (len(p) >= 8
                and any(c.islower() for c in p)
                and any(c.isupper() for c in p)
                and any(c.isdigit() for c in p)
                and any(c in "!@#$%^&*()-+" for c in p)
                and all(a != b for a, b in zip(p, p[1:])))  # no character twice in a row
