class Solution:
    def maxBalancedShipments(self, weight: List[int]) -> int:
        count = top = 0  # top: largest weight since the last shipment
        for w in weight:
            if w < top:
                count += 1  # the last parcel is lighter than the largest: balanced
                top = 0  # start a new shipment
            else:
                top = w
        return count
