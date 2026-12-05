class Solution:
    def maxWeight(self, pizzas: List[int]) -> int:
        a = sorted(pizzas, reverse=True)
        days = len(a) // 4
        odd, even = (days + 1) // 2, days // 2
        return sum(a[:odd]) + sum(a[odd + 1: odd + 2 * even: 2])  # odd days: largest; even days: every second one
