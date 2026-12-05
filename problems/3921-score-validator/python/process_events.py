class Solution:
    def scoreValidator(self, events: List[str]) -> List[int]:
        score = counter = 0
        for e in events:
            if counter == 10:
                break  # stop at the tenth W
            if e == "W":
                counter += 1
            elif e in ("WD", "NB"):
                score += 1
            else:
                score += int(e)  # "0" to "6"
        return [score, counter]
