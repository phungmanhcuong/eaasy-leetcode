class Solution:
    def maxSatisfied(self, customers: List[int], grumpy: List[int], minutes: int) -> int:
        base = gain = best_gain = 0  # satisfied anyway; recovered inside the current window; best window
        for i, (c, g) in enumerate(zip(customers, grumpy)):
            if g == 0:
                base += c
            else:
                gain += c  # enters the window
            if i >= minutes and grumpy[i - minutes]:
                gain -= customers[i - minutes]  # leaves the window
            best_gain = max(best_gain, gain)
        return base + best_gain
