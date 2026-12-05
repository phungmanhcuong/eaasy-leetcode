class Twitter:
    def __init__(self):
        self.clock = 0
        self.tweets = defaultdict(list)  # user -> [(time, tweetId)], oldest first
        self.following = defaultdict(set)

    def postTweet(self, userId: int, tweetId: int) -> None:
        self.tweets[userId].append((self.clock, tweetId))
        self.clock += 1

    def getNewsFeed(self, userId: int) -> List[int]:
        candidates = []
        for author in self.following[userId] | {userId}:
            candidates.extend(self.tweets.get(author, [])[-10:])  # only an author's 10 newest can be in the feed
        candidates.sort(reverse=True)  # newest first
        return [tweet for _, tweet in candidates[:10]]

    def follow(self, followerId: int, followeeId: int) -> None:
        self.following[followerId].add(followeeId)

    def unfollow(self, followerId: int, followeeId: int) -> None:
        self.following[followerId].discard(followeeId)
