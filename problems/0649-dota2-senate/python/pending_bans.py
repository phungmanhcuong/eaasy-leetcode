class Solution:
    def predictPartyVictory(self, senate: str) -> str:
        alive = list(senate)
        ban = {"R": 0, "D": 0}  # bans already issued against senators of each party not reached yet
        other = {"R": "D", "D": "R"}
        while True:
            nxt = []
            for c in alive:
                if ban[c] > 0:
                    ban[c] -= 1  # this senator loses the right to act
                else:
                    ban[other[c]] += 1  # acts: bans the next opposing senator in turn order
                    nxt.append(c)
            if "R" not in nxt:
                return "Dire"
            if "D" not in nxt:
                return "Radiant"
            alive = nxt
