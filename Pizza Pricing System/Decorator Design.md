# Pizza pricing decorator

```mermaid
classDiagram
    class PizzaPricing {
        +addTopping(String topping, int servingsCount) boolean
        +getFinalPrice() int
    }
    class PriceComponent {
        <<interface>>
        +calculate(size, toppings) BigDecimal
    }
    class BasePrice {
        <<record>>
    }
    class CatalogToppings {
        <<record>>
    }
    class AdjustSubtotal {
        <<record>>
    }
    class ApplyTax {
        <<record>>
    }
    class SubtotalRule {
        <<interface>>
        +apply(size, toppings, subtotal) BigDecimal
    }
    class ToppingRule {
        <<interface>>
        +allows(size, proposedToppings) boolean
    }

    PizzaPricing --> Pizza : adds and reads toppings
    PizzaPricing --> PriceComponent : holds outermost component
    Pizza --> ToppingRule : checks proposed servings
    ToppingRule <|.. HealthConstraintRule

    PriceComponent <|.. BasePrice
    PriceComponent <|.. CatalogToppings
    PriceComponent <|.. AdjustSubtotal
    PriceComponent <|.. ApplyTax

    CatalogToppings --> PriceComponent : wraps
    AdjustSubtotal --> PriceComponent : wraps
    ApplyTax --> PriceComponent : wraps
    AdjustSubtotal --> SubtotalRule : applies
```

`BasePrice` is the component at the center of the chain. Each decorator implements the same `PriceComponent` interface, calls the component it wraps, and adjusts the returned price.

```text
Base price -> Catalog topping charges -> Cheeseburst discount -> Optional promos -> Tax
```

`CatalogToppings` charges the listed price for each serving. `AdjustSubtotal` applies the cheeseburst volume discount, then another `AdjustSubtotal` wraps the chain for each configured promo. `ApplyTax` taxes the resulting subtotal and uses 1.30 times the base tax rate when cheeseburst is present. `PizzaPricing` rounds the final result once, using half-up rounding.

`Pizza` runs `HealthConstraintRule` followed by any custom topping rules before committing an addition. A new size cap or incompatible combo can use `ToppingRule`. A new promotion can use `SubtotalRule` and reuse the `AdjustSubtotal` decorator.
