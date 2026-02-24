# Problem This Project Solves

## Overview

**MealHub** is a small in-memory system that demonstrates how to run a **multi-vendor meal ordering flow** where:

- Multiple **diners** (restaurants) offer a **menu** and have limited **processing slots**.
- **Orders** are placed as a list of dish names; the system picks a diner that has all items and enough capacity.
- **Slot capacity** is consumed when an order is accepted and freed when the order is **dispatched**.
- **Commands** (place order, update price, dispatch) can be supplied **out of order** with timestamps; the system **sorts by time** and executes in chronological order so behavior is deterministic and correct.

## What Problem It Solves

1. **Vendor onboarding and menu management**  
   Register diners with a list of dishes and a slot capacity; update dish price/availability and capacity over time.

2. **Order placement with capacity and availability**  
   Place an order only if some diner has every requested dish and enough free slots. Avoids overloading a single diner.

3. **Deterministic replay of operations**  
   Input is a list of timestamped commands (possibly out of order). The runner sorts by timestamp and runs them in order, so the same input always produces the same outcome—useful for testing, auditing, or event-sourcing style replay.

4. **Slot-based capacity**  
   Each accepted order uses slots; dispatching an order frees those slots so new orders can be placed. This keeps the model simple while reflecting “limited concurrent orders per diner.”

5. **Pluggable diner selection**  
   The diner that gets an order is chosen by a strategy (e.g., most free slots). The design allows swapping strategies without changing the rest of the flow.

