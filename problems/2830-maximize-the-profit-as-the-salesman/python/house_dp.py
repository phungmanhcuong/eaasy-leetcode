class Solution:
    def maximizeTheProfit(self, n: int, offers: List[List[int]]) -> int:
        ending_at = defaultdict(list)  # offers grouped by their last house
        for start, end, gold in offers:
            ending_at[end].append((start, gold))
        best = [0] * (n + 1)  # best[i]: most gold from houses 0..i-1
        for i in range(1, n + 1):
            best[i] = best[i - 1]  # house i - 1 stays unsold
            for start, gold in ending_at[i - 1]:
                best[i] = max(best[i], best[start] + gold)  # sell houses start..i-1 to this buyer
        return best[n]
