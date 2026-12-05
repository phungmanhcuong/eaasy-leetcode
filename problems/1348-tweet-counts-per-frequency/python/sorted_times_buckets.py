class TweetCounts:
    def __init__(self):
        self.times = defaultdict(list)  # name -> sorted list of times

    def recordTweet(self, tweetName: str, time: int) -> None:
        insort(self.times[tweetName], time)

    def getTweetCountsPerFrequency(self, freq: str, tweetName: str, startTime: int, endTime: int) -> List[int]:
        size = {"minute": 60, "hour": 3600, "day": 86400}[freq]
        counts = [0] * ((endTime - startTime) // size + 1)
        ts = self.times[tweetName]
        for t in ts[bisect_left(ts, startTime) : bisect_right(ts, endTime)]:  # only times inside the range
            counts[(t - startTime) // size] += 1  # which chunk this time falls into
        return counts
