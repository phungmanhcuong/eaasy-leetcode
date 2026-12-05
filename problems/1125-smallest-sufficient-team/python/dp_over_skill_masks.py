class Solution:
    def smallestSufficientTeam(self, req_skills: List[str], people: List[List[str]]) -> List[int]:
        bit = {skill: i for i, skill in enumerate(req_skills)}
        team = {0: []}  # covered skills (bit mask) -> a smallest team that covers exactly them
        for p, person in enumerate(people):
            skills = 0
            for s in person:
                skills |= 1 << bit[s]
            if not skills:
                continue
            for mask, members in list(team.items()):  # a snapshot: each person joins a team at most once
                nxt = mask | skills
                if nxt not in team or len(team[nxt]) > len(members) + 1:
                    team[nxt] = members + [p]
        return team[(1 << len(req_skills)) - 1]
