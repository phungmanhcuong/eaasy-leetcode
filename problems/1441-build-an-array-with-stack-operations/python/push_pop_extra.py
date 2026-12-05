class Solution:
    def buildArray(self, target: List[int], n: int) -> List[str]:
        ops = []
        nxt = 1  # the next number in the stream
        for t in target:
            ops += ["Push", "Pop"] * (t - nxt)  # numbers not in the target: push, then pop right away
            ops.append("Push")
            nxt = t + 1
        return ops  # stop after the last target number: the rest of the stream is not read
