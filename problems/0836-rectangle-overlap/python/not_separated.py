class Solution:
    def isRectangleOverlap(self, rec1: List[int], rec2: List[int]) -> bool:
        separated = (rec1[2] <= rec2[0]  # rec1 is to the left of rec2
                     or rec2[2] <= rec1[0]  # rec1 is to the right
                     or rec1[3] <= rec2[1]  # rec1 is below
                     or rec2[3] <= rec1[1])  # rec1 is above
        return not separated
