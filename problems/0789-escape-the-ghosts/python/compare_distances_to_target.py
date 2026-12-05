class Solution:
    def escapeGhosts(self, ghosts: List[List[int]], target: List[int]) -> bool:
        tx, ty = target
        mine = abs(tx) + abs(ty)  # you start at the origin
        # a ghost that can be at the target no later than you wins
        return all(abs(gx - tx) + abs(gy - ty) > mine for gx, gy in ghosts)
