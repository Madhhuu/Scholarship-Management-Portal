# Day 13: Functional Programming Output

## Program

`FilterEngine.java`

## Output

```text
Filtered Products:
Laptop | Electronics | ₹55000.0 | In Stock: true
Phone | Electronics | ₹25000.0 | In Stock: true

Electronics OR Fashion:
Laptop | Electronics | ₹55000.0 | In Stock: true
Phone | Electronics | ₹25000.0 | In Stock: true
Headphones | Electronics | ₹1500.0 | In Stock: false
Shoes | Fashion | ₹2500.0 | In Stock: true
Watch | Fashion | ₹4000.0 | In Stock: true

Out of Stock:
Headphones | Electronics | ₹1500.0 | In Stock: false

Product Names:
LAPTOP
PHONE
HEADPHONES
SHOES
WATCH

Supplier Product:
Default Product | General | ₹500.0 | In Stock: true

Products Above ₹3000:
Laptop | Electronics | ₹55000.0 | In Stock: true
Phone | Electronics | ₹25000.0 | In Stock: true
Watch | Fashion | ₹4000.0 | In Stock: true

Selected Category: Fashion
Shoes | Fashion | ₹2500.0 | In Stock: true
Watch | Fashion | ₹4000.0 | In Stock: true
```

## Concepts Demonstrated

| Concept | Used In |
|---|---|
| Lambda | Price and category filters |
| Predicate | Product filtering |
| `and()` | Price + category + stock |
| `or()` | Electronics OR Fashion |
| `negate()` | Out-of-stock products |
| Function | Product name transformation |
| `andThen()` | Name → uppercase |
| Consumer | Product printing |
| Supplier | Default product creation |
| Method reference | `Product::isInStock`, `Product::getName`, `System.out::println` |
| Custom Functional Interface | `ProductChecker` |
| Effectively-final capture | `selectedCategory` |

## Key Learning

Functional programming reduces repetitive code.

Instead of writing separate control-flow logic for every condition, predicates and functions express the operation directly.

Method references make suitable lambdas shorter and clearer.

## Git

```bash
git add Daily Task/day-13-functional-programming/
git commit -m "Complete Day 13 Functional Programming"
git push origin main
```

## Day 13 Completion

- [x] Lambda expressions
- [x] Predicate
- [x] Function
- [x] Consumer
- [x] Supplier
- [x] Predicate composition
- [x] Function composition
- [x] Method references
- [x] Custom `@FunctionalInterface`
- [x] Effectively-final capture
- [x] Product Filter Engine