# How to solve a problem

A method you can follow on any problem, before you know which technique it needs. Six steps. Each step is shown on
problems from this repo, so you can open the page and see the step done in full.

[Problem families](families.md) is the companion page: it helps you match a new problem to one you have seen.
[Recipes](recipes.md) shows the common techniques as tested code.

## The six steps at a glance

| Step | You ask | You write down |
|---|---|---|
| 1. Restate | What exactly goes in and comes out? | One sentence, with no story in it |
| 2. Read the limits | How big is n? | The slowest running time that still fits |
| 3. Brute force | What is the obvious way, ignoring speed? | Working code: your reference answer |
| 4. Find the repeated work | What does the brute force compute again and again? | The tool that stores or skips it |
| 5. Prove it | Why is the faster version still right? | One sentence: the invariant or the argument |
| 6. Break it | Which input would catch a nearly right solution? | Edge cases, run as tests |

## 1. Restate the task

Remove the story. Write the input as plain things (a list of numbers, a grid, a graph, a set of intervals) and the
output as one value, one list, or yes/no. Say what "best" means: smallest, largest, count, or any valid answer.

- [875. Koko Eating Bananas](../problems/0875-koko-eating-bananas/README.md): "bananas, piles, hours" becomes *the smallest whole number `s` such that the sum of `ceil(p / s)` is at
  most `h`*. Now it is clearly a search over `s`.
- [994. Rotting Oranges](../problems/0994-rotting-oranges/README.md): "oranges rot" becomes *the largest distance from any rotten cell to a fresh cell in a grid*.

If the restated version reminds you of a problem you know, go straight to [Problem families](families.md).

## 2. Read the limits and pick the time you can afford

A judge runs about 10⁸ simple steps per second. The size of n tells you which running time fits, and that
narrows the techniques down a lot.

| n is at most | Time that fits | Typical techniques | Example |
|---|---|---|---|
| 10 | O(n!) | try every order | [46. Permutations](../problems/0046-permutations/README.md) |
| 20 | O(2ⁿ) or O(2ⁿ · n) | every subset, bitmask DP | [78. Subsets](../problems/0078-subsets/README.md) |
| 500 | O(n³) | DP over intervals, Floyd-Warshall | [312. Burst Balloons](../problems/0312-burst-balloons/README.md) |
| 5,000 | O(n²) | DP over pairs, every pair | [1143. Longest Common Subsequence](../problems/1143-longest-common-subsequence/README.md) |
| 10⁵ to 10⁶ | O(n log n) or O(n) | sort, heap, binary search, window, prefix sums, hash map | [560. Subarray Sum Equals K](../problems/0560-subarray-sum-equals-k/README.md) |
| 10⁹ or more | O(log n) or O(1) | binary search on the value, a formula, fast power | [50. Pow(x, n)](../problems/0050-powx-n/README.md) |

Small limits are a hint too: n ≤ 20 almost always means "try every subset".

## 3. Write the brute force first

Write the slow, obvious version, even if it would time out. It is worth it for three reasons:

- It forces you to understand the task (step 1 often has a mistake that only shows up here).
- It is the reference answer you test the fast version against.
- Step 4 starts from it.

Every problem folder in this repo keeps such a version. [560. Subarray Sum Equals K](../problems/0560-subarray-sum-equals-k/README.md) has `brute_force` (check every subarray, O(n²))
next to `prefix_count_map` (O(n)).

## 4. Find the repeated work

Look at the brute force and ask: *what does it compute more than once?* The answer names the tool.

| The brute force keeps ... | Use | Example |
|---|---|---|
| scanning the list to find a partner value | a hash map of what was seen | [1. Two Sum](../problems/0001-two-sum/README.md) |
| re-adding the same range of numbers | prefix sums | [560. Subarray Sum Equals K](../problems/0560-subarray-sum-equals-k/README.md) |
| re-checking a window that only moved by one | a sliding window | [3. Longest Substring Without Repeating Characters](../problems/0003-longest-substring-without-repeating-characters/README.md) |
| re-solving the same smaller problem | dynamic programming (store each sub-answer) | [322. Coin Change](../problems/0322-coin-change/README.md) |
| searching for the smallest (or largest) item left | a heap | [215. Kth Largest Element in an Array](../problems/0215-kth-largest-element-in-an-array/README.md) |
| looking back for the next bigger value | a monotonic stack | [739. Daily Temperatures](../problems/0739-daily-temperatures/README.md) |
| trying every possible answer value one by one | binary search on the answer | [875. Koko Eating Bananas](../problems/0875-koko-eating-bananas/README.md) |
| re-checking whether two items are connected | union-find | [684. Redundant Connection](../problems/0684-redundant-connection/README.md) |
| comparing every pair, when sorting would put them side by side | sort, then one pass or two pointers | [167. Two Sum II - Input Array Is Sorted](../problems/0167-two-sum-ii-input-array-is-sorted/README.md) |

## 5. Prove it is correct

A faster solution skips work. You need one sentence that says why the skipped work could not change the answer.
Almost every proof here is one of four kinds:

| Kind of argument | It says | Example |
|---|---|---|
| Invariant | "This fact is true before and after every step of the loop" | [1. Two Sum](../problems/0001-two-sum/README.md): every value left of `i` is in the map |
| Exchange argument (greedy) | "Swapping any other choice for mine never makes the answer worse" | [435. Non-overlapping Intervals](../problems/0435-non-overlapping-intervals/README.md): keeping the interval that ends first leaves the most room |
| Monotone answer (binary search) | "If x works, every bigger x works too" | [875. Koko Eating Bananas](../problems/0875-koko-eating-bananas/README.md): a faster speed never needs more hours |
| Optimal substructure (DP) | "The best answer is made of best answers to smaller parts" | [322. Coin Change](../problems/0322-coin-change/README.md): the best for `a` is one coin plus the best for `a - coin` |

If you cannot write the sentence, the fast version is probably wrong. Test it against the brute force on small
random inputs.

## 6. Break it on purpose

A nearly right solution passes the examples and fails on one of these. Each problem's `cases.json` holds the ones
that matter for it.

| Input | What it catches |
|---|---|
| empty, or one element | loops that assume two items, `max()` of nothing |
| all values equal | `<` versus `<=`, duplicates handled twice |
| negative numbers, zero | sliding windows on sums, products that flip sign |
| already sorted, reverse sorted | worst cases for naive quicksort and greedy rules |
| the largest n and values | time limit, integer overflow (Java `int`) |
| answer at the first or last position | off-by-one at the ends |
| no valid answer | the `-1` / empty-list path |

[Recipes](recipes.md) shows this step for real: for 20 techniques, a typical bug was planted in a tested solution,
and the page names the cases that caught it.

## When you are stuck

Try these in order. Each one turns the problem into a different one that may be easier.

1. **Solve a smaller version.** n = 1, 2, 3 by hand. The pattern often shows up by n = 4.
2. **Sort the input.** Many problems get easy once equal or close values are next to each other.
3. **Fix one thing, search for the other.** Fix the right end, find the best left end. Fix one value, look up its
   partner.
4. **Count the opposite.** "Subarrays with at least one X" = all subarrays − subarrays with no X.
5. **Go backwards.** Process from the end, or reverse time (remove becomes add, which union-find can do).
6. **Guess the answer and check it.** If checking a guess is easy and the answer is monotone, binary search it.
7. **Change the domain.** A grid is a graph. A string is a list of numbers. A subset is a bitmask. See the
   [disguise table](families.md#the-same-problem-in-another-form).
