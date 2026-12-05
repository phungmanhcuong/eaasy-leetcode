class Solution:
    def generateParenthesis(self, n: int) -> List[str]:
        by_pairs = [[""]]  # zero pairs: the empty string
        for k in range(1, n + 1):
            # every string with k pairs is "(" + inside + ")" + after, with inside + after using k - 1 pairs
            by_pairs.append(
                [
                    f"({a}){b}"
                    for inside in range(k)
                    for a in by_pairs[inside]
                    for b in by_pairs[k - 1 - inside]
                ]
            )
        return by_pairs[n]
