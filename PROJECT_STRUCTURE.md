# MealHub – Project Structure

In-memory multi-vendor meal ordering system. See **PROBLEM.md** for what problem this solves.

---

## Directory Layout

```
foodKart/
├── PROBLEM.md              # What problem this solves (for LinkedIn/portfolio)
├── PROJECT_STRUCTURE.md    # This file
│
└── src/
    └── mealhub/
        ├── model/                     # Domain types
        │   ├── Diner.java             # Vendor: id, name, address, slot capacity, dishes
        │   ├── Dish.java              # Menu item: id, name, price, available
        │   ├── MealOrder.java         # Order: id, diner, line items, state, total
        │   └── OrderState.java        # Enum: PENDING → DISPATCHED → …
        │
        ├── service/                   # Business logic
        │   ├── DinerService.java
        │   ├── DinerServiceImpl.java
        │   ├── MealOrderService.java
        │   └── MealOrderServiceImpl.java
        │
        ├── strategy/                  # How to choose which diner gets an order
        │   ├── DinerSelectionStrategy.java
        │   └── CapacityBasedDinerStrategy.java
        │
        ├── runner/                    # Timestamped command execution
        │   ├── CommandRunner.java     # Parse, sort by time, run
        │   └── TimedCommand.java
        │
        └── MealHubApp.java            # Entry point & sample commands
```

Package: `mealhub.*`  
Source root: `src/`

---

## Layers

| Layer    | Role |
|----------|------|
| **model**  | Diner, Dish, MealOrder, OrderState |
| **service** | Diner registration/menu/capacity; place order, dispatch, list dispatched |
| **strategy** | Pluggable diner selection (e.g. by free slots) |
| **runner** | Read commands, sort by timestamp, delegate to services |

---

## Run

From project root:

```bash
javac -d out src/mealhub/model/*.java src/mealhub/service/*.java \
             src/mealhub/strategy/*.java src/mealhub/runner/*.java \
             src/mealhub/MealHubApp.java

java -cp out mealhub.MealHubApp
```

On Windows PowerShell, use semicolons for line continuation if needed.

---

## Tech

- **Language:** Java  
- **Build:** Plain javac (no Maven/Gradle)  
- **Data:** In-memory  
- **I/O:** Commands via list of strings; output to stdout  
