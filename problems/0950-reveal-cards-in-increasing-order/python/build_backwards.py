class Solution:
    def deckRevealedIncreasing(self, deck: List[int]) -> List[int]:
        pile = deque()  # the deck as it was just before each reveal, top first
        for card in sorted(deck, reverse=True):
            if pile:
                pile.appendleft(pile.pop())  # undo "move the top card to the bottom"
            pile.appendleft(card)  # undo "reveal the top card"
        return list(pile)
