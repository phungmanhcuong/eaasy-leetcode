class Solution:
    def camelMatch(self, queries: List[str], pattern: str) -> List[bool]:
        def matches(query: str) -> bool:
            p = 0  # next pattern character to be found
            for c in query:
                if p < len(pattern) and c == pattern[p]:
                    p += 1
                elif c.isupper():
                    return False  # only lowercase letters may be inserted
            return p == len(pattern)

        return [matches(q) for q in queries]
