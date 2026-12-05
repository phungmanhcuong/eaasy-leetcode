class Solution:
    def countTasks(self, tasks: List[int], shifts: List[int]) -> List[int]:
        n = len(tasks)
        pre = list(accumulate(tasks, initial=0))  # pre[i] = time to finish the first i tasks
        done, ans = 0, []  # done: work done in the current round
        for s in shifts:
            if done + s >= pre[n]:
                done = 0  # every task finished: the rest of the shift is lost and the next round starts
                ans.append(0)
            else:
                done += s
                ans.append(n - (bisect_right(pre, done) - 1))  # finished tasks: pre[k] <= done
        return ans
