class Solution:
    def minNumberOfFrogs(self, croakOfFrogs: str) -> int:
        word = "croak"
        stage = [0] * 5  # stage[i]: frogs whose last sound was word[i]
        active = most = 0
        for ch in croakOfFrogs:
            i = word.index(ch)
            if i == 0:
                active += 1  # a frog starts croaking (possibly one that finished before)
                most = max(most, active)
            else:
                if stage[i - 1] == 0:
                    return -1  # no frog is waiting to make this sound
                stage[i - 1] -= 1
            if i == 4:
                active -= 1  # this frog finished
            else:
                stage[i] += 1
        return most if active == 0 else -1  # every croak must be complete
