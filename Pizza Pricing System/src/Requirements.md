## Requirements
* Implement low level design of pizza pricing system.
  System should support initializing a new pizza, adding toppings to it and calculating final price of pizza.
  Toppings Catalog (With Per-Serving Cost in units)
  
| Topping | Cost per serving|
| --- |---|
|cheeseburst |	100
|  corn	| 50
|  onion  | 	30
|  capsicum	| 50
|  pineapple |	60
|  mushroom	| 40

### Business Rules that your system must follow:
#### Cheeseburst Tax Uplift
* Cheeseburst is considered unhealthy food and attracts more tax.
* If at least one serving of cheeseburst is present, increase the pizza’s entire tax rate by +30% of its current value (one-time uplift).
* Example: base tax 10 → 10 + 0.30 × 10 = 13.
* Additional cheeseburst servings do not further change tax.
#### Cheeseburst Volume Discount
*First serving costs 100; each additional serving costs 70.
#### Health Constraint (Mutual Exclusion)
* mushroom is considered healthy food and it cannot be added if cheeseburst is already present, also cheeseburst cannot be added if mushroom is already present.
* On violation, addTopping returns false and there is no state change.
* Your implementation should make it easy to add new rules later (for example, size-based caps, combos, promos) .

