class Solution:
    def placeWordInCrossword(self, board: List[List[str]], word: str) -> bool:
        def slots(lines):
            for line in lines:
                for slot in "".join(line).split("#"):  # maximal runs between blocked cells
                    yield slot

        def fits(slot: str, w: str) -> bool:
            return len(slot) == len(w) and all(c in (" ", x) for c, x in zip(slot, w))

        rows = board
        cols = [list(col) for col in zip(*board)]
        return any(fits(s, word) or fits(s, word[::-1]) for s in slots(rows + cols))
