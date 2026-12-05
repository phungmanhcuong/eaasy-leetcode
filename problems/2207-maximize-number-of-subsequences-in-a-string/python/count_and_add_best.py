class Solution:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        a, b = pattern
        pairs = count_a = count_b = 0
        for c in text:
            if c == b:
                pairs += count_a  # pairs with every earlier a (checked before counting c as an a)
                count_b += 1
            if c == a:
                count_a += 1
        return pairs + max(count_a, count_b)  # a at the front pairs with every b; b at the end with every a
