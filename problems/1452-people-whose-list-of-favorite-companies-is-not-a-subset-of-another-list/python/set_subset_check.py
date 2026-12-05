class Solution:
    def peopleIndexes(self, favoriteCompanies: List[List[str]]) -> List[int]:
        sets = [set(f) for f in favoriteCompanies]
        # lists are all different, so a subset of another list is a strictly smaller one (the < test)
        return [i for i, s in enumerate(sets) if not any(i != j and s < t for j, t in enumerate(sets))]
