class Solution:
    def bestHand(self, ranks: List[int], suits: List[str]) -> str:
        if len(set(suits)) == 1:
            return "Flush"
        most = max(Counter(ranks).values())
        if most >= 3:
            return "Three of a Kind"  # four of a kind also counts as three
        return "Pair" if most == 2 else "High Card"
