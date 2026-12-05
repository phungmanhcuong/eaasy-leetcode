class Twitter:
    def __init__(self):
        self.clock = 0  # a global counter orders all tweets
        self.tweets = defaultdict(list)  # user -> [(time, tweetId)], oldest first
        self.following = defaultdict(set)

    def postTweet(self, userId: int, tweetId: int) -> None:
        self.tweets[userId].append((self.clock, tweetId))
        self.clock += 1

    def getNewsFeed(self, userId: int) -> List[int]:
        # heap entries (-time, tweetId, author, index in the author's list): the newest tweet on top
        heap = []
        for author in self.following[userId] | {userId}:
            posts = self.tweets.get(author)
            if posts:
                time, tweet = posts[-1]  # each author starts with the newest tweet
                heap.append((-time, tweet, author, len(posts) - 1))
        heapify(heap)
        feed = []
        while heap and len(feed) < 10:
            _, tweet, author, i = heappop(heap)
            feed.append(tweet)
            if i > 0:  # the same author's next older tweet becomes a candidate
                time, older = self.tweets[author][i - 1]
                heappush(heap, (-time, older, author, i - 1))
        return feed

    def follow(self, followerId: int, followeeId: int) -> None:
        self.following[followerId].add(followeeId)

    def unfollow(self, followerId: int, followeeId: int) -> None:
        self.following[followerId].discard(followeeId)
