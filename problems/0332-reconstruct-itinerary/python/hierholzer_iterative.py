class Solution:
    def findItinerary(self, tickets: List[List[str]]) -> List[str]:
        flights = defaultdict(list)
        for src, dst in sorted(tickets, reverse=True):
            flights[src].append(dst)  # reverse sorted: pop() takes the smallest destination
        route = []
        stack = ["JFK"]
        while stack:
            if flights[stack[-1]]:
                stack.append(flights[stack[-1]].pop())  # keep flying along the smallest remaining ticket
            else:
                route.append(stack.pop())  # stuck: this airport comes last among what is still unplaced
        return route[::-1]
