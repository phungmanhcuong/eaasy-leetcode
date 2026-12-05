class Solution:
    def knightDialer(self, n: int) -> int:
        mod = 1_000_000_007
        if n == 1:
            return 10  # key 5 can only be a number of length 1
        # counts PER KEY of each class: corners {1,3,7,9}, sides {4,6}, middles {2,8}, zero {0}
        corner = side = middle = zero = 1
        for _ in range(n - 1):
            corner, side, middle, zero = (
                (side + middle) % mod,  # a corner is reached from one side key and one middle key
                (2 * corner + zero) % mod,  # a side key from two corners and from zero
                2 * corner % mod,  # 2 and 8 from two corners each
                2 * side % mod,  # zero from 4 and 6
            )
        return (4 * corner + 2 * side + 2 * middle + zero) % mod
