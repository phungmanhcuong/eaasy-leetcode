class Solution:
    def numberOfWeakCharacters(self, properties: List[List[int]]) -> int:
        weak = best_defense = 0  # the highest defense among characters with a higher attack
        # strongest attack first; for equal attack the lower defense first, so equals never count as stronger
        for attack, defense in sorted(properties, key=lambda c: (-c[0], c[1])):
            if defense < best_defense:
                weak += 1
            best_defense = max(best_defense, defense)
        return weak
