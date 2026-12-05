class Solution:
    def deckRevealedIncreasing(self, deck: List[int]) -> List[int]:
        positions = deque(range(len(deck)))  # positions of the deck, top first
        res = [0] * len(deck)
        for card in sorted(deck):
            res[positions.popleft()] = card  # this position is revealed next: it gets the next smallest card
            if positions:
                positions.append(positions.popleft())  # the following position goes to the bottom
        return res
