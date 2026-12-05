class Solution:
    def beautifulArray(self, n: int) -> List[int]:
        @cache
        def build(m: int) -> Tuple[int, ...]:
            if m == 1:
                return (1,)
            odds = tuple(2 * x - 1 for x in build((m + 1) // 2))  # 1, 3, 5, ... in a beautiful order
            evens = tuple(2 * x for x in build(m // 2))  # 2, 4, 6, ... in a beautiful order
            return odds + evens

        return list(build(n))
