## The task

Customers arrive in order; one chef cooks their orders one at a time, in arrival order. A customer's waiting
time is from arrival until their food is done. Return the average waiting time.

## Background

**Keep the chef's clock.** The chef starts an order when both the chef and the customer are there:
`max(chef free time, arrival)`. The order is done `cook` time later. The waiting time is "done − arrival".

**Use 64-bit totals.** 10⁵ customers each waiting up to about 10⁹ adds up past 32 bits.

## Approaches

### 1. Keep the time the chef becomes free; each customer starts at max(arrival, that time) and waits until their order is done

**Complexity.** O(n) time, O(1) space.

<!-- code: chef_clock -->

## The general form

*One server handling jobs in order: track when the server is next free.*

- 1701 Average Waiting Time.
- 1834 Single-Threaded CPU.

## Edge cases

- The chef idle between customers.
- Large totals.

## Related problems

- 1834.
