class Solution:
    def timeRequiredToBuy(self, tickets: List[int], k: int) -> int:
        # people up to k get a turn in person k's last round too; people after k do not
        return sum(min(t, tickets[k] if i <= k else tickets[k] - 1) for i, t in enumerate(tickets))
