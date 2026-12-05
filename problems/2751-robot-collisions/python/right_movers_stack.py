class Solution:
    def survivedRobotsHealths(self, positions: List[int], healths: List[int], directions: str) -> List[int]:
        h = healths[:]
        right = []  # robots moving right that are still alive
        for i in sorted(range(len(positions)), key=lambda i: positions[i]):  # left to right
            if directions[i] == "R":
                right.append(i)
                continue
            while h[i] > 0 and right:  # a left-mover meets the nearest right-mover
                j = right[-1]
                if h[j] < h[i]:
                    h[j] = 0
                    right.pop()
                    h[i] -= 1
                elif h[j] > h[i]:
                    h[i] = 0
                    h[j] -= 1
                else:
                    h[i] = h[j] = 0
                    right.pop()
        return [v for v in h if v > 0]  # survivors, in the input order
