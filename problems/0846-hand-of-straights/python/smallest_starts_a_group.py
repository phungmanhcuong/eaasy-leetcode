class Solution:
    def isNStraightHand(self, hand: List[int], groupSize: int) -> bool:
        if len(hand) % groupSize:
            return False
        count = Counter(hand)
        for start in sorted(count):  # the smallest remaining card must begin a group
            copies = count[start]  # ... and so must every copy of it
            if copies == 0:
                continue  # used up by earlier groups
            for v in range(start, start + groupSize):
                if count[v] < copies:
                    return False  # not enough cards to continue these groups
                count[v] -= copies
        return True
