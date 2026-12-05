class Solution:
    def calculateTax(self, brackets: List[List[int]], income: int) -> float:
        tax, prev = 0.0, 0  # prev: the upper bound of the previous bracket
        for upper, percent in brackets:
            taxed = min(income, upper) - prev  # the part of the income inside this bracket
            if taxed <= 0:
                break
            tax += taxed * percent / 100
            prev = upper
        return tax
