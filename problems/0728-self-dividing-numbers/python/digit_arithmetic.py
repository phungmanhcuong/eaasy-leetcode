class Solution:
    def selfDividingNumbers(self, left: int, right: int) -> List[int]:
        def self_dividing(x: int) -> bool:
            rest = x
            while rest:
                rest, digit = divmod(rest, 10)
                if digit == 0 or x % digit:  # test for zero first: it must not be used as a divisor
                    return False
            return True

        return [x for x in range(left, right + 1) if self_dividing(x)]
