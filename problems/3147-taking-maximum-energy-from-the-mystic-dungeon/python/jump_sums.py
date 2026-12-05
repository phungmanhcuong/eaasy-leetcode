class Solution:
    def maximumEnergy(self, energy: List[int], k: int) -> int:
        n = len(energy)
        gain = energy[:]  # energy collected when starting at i
        for i in range(n - k - 1, -1, -1):
            gain[i] += gain[i + k]
        return max(gain)
