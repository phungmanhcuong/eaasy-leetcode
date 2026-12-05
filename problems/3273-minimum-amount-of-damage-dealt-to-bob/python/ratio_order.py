class Solution:
    def minDamage(self, power: int, damage: List[int], health: List[int]) -> int:
        time = [(h + power - 1) // power for h in health]  # seconds to kill each enemy
        # i before j when time[i] / damage[i] < time[j] / damage[j]
        order = sorted(range(len(damage)), key=cmp_to_key(lambda a, b: time[a] * damage[b] - time[b] * damage[a]))
        alive = sum(damage)
        result = 0
        for i in order:
            result += alive * time[i]  # everyone still alive hits Bob while we kill i
            alive -= damage[i]
        return result
