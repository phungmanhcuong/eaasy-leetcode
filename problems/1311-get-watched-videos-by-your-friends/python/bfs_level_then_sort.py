class Solution:
    def watchedVideosByFriends(
        self, watchedVideos: List[List[str]], friends: List[List[int]], id: int, level: int
    ) -> List[str]:
        seen = {id}
        current = [id]
        for _ in range(level):  # expand one ring of friends at a time
            nxt = []
            for person in current:
                for f in friends[person]:
                    if f not in seen:
                        seen.add(f)
                        nxt.append(f)
            current = nxt
        count = Counter(v for person in current for v in watchedVideos[person])
        return sorted(count, key=lambda v: (count[v], v))  # by how often, then alphabetically
