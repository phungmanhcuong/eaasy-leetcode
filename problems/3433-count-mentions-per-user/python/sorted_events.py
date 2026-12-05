class Solution:
    def countMentions(self, numberOfUsers: int, events: List[List[str]]) -> List[int]:
        back_online = [0] * numberOfUsers  # the time each user is online again
        count = [0] * numberOfUsers
        for kind, time, data in sorted(events, key=lambda e: (int(e[1]), e[0] != "OFFLINE")):
            t = int(time)
            if kind == "OFFLINE":
                back_online[int(data)] = t + 60
                continue
            for token in data.split():
                if token == "ALL":
                    count = [c + 1 for c in count]
                elif token == "HERE":
                    count = [c + (back_online[u] <= t) for u, c in enumerate(count)]  # online now
                else:
                    count[int(token[2:])] += 1  # "id7" -> user 7
        return count
