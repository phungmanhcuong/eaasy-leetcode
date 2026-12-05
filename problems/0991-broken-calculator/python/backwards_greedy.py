class Solution:
    def brokenCalc(self, startValue: int, target: int) -> int:
        operations = 0
        while target > startValue:
            if target % 2 == 0:
                target //= 2  # undo a doubling
            else:
                target += 1  # undo a decrement, to make the number even
            operations += 1
        return operations + (startValue - target)  # below the start only "undo decrement" steps remain
