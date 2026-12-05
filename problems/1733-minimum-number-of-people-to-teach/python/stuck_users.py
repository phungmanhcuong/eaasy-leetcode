class Solution:
    def minimumTeachings(self, n: int, languages: List[List[int]], friendships: List[List[int]]) -> int:
        knows = [set()] + [set(langs) for langs in languages]  # users are numbered from 1
        stuck = set()  # users in a friendship with no shared language
        for a, b in friendships:
            if not knows[a] & knows[b]:
                stuck.update((a, b))
        # teach one language to every stuck user who lacks it; choose the language needing the fewest lessons
        return min((sum(1 for u in stuck if lang not in knows[u]) for lang in range(1, n + 1)), default=0)
