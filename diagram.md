From the initial user stories, these are the features we want and need, dumbed down.

1. add a bagel to a basket
2. remove a bagel from a basket
3. know when the basket is full, this also mean we need a limit for the basket capacity.
4. The admin/manager has the power to change the limit of the basket. We will do it so that it means that we can also change an already existing basket and not just upping the limit
5. know when I try to remove something that isn't in the basket at all.
6. know the total cost of everything in the basket.
7. know the cost of a single item before I put it in the basket.
8. put fillings on a bagel.
9. know the cost of a filling before I put it on the bagel.
10. only be allowed to order things that actually exist in the inventory.

## Domain model

```mermaid
classDiagram
    class Item {
        <<abstract>>
        -String sku
        -String name
        -String variant
        -double price
        +getSku() String
        +getName() String
        +getVariant() String
        +getPrice() double
    }

    class Bagel {
        -List~Filling~ fillings
        +addFilling(Filling filling) boolean
        +getFillings() List~Filling~
        +getPrice() double
    }

    class Coffee {
    }

    class Filling {
    }

    class Inventory {
        -Map~String, Item~ catalogue
        +has(String sku) boolean
        +priceOf(String sku) double
        +createBagel(String sku) Bagel
        +createCoffee(String sku) Coffee
        +createFilling(String sku) Filling
    }

    class Basket {
        -int capacity
        -List~Item~ items
        +add(Item item) boolean
        +remove(String sku) boolean
        +isFull() boolean
        +size() int
        +getCapacity() int
        +setCapacity(int newCapacity) boolean
        +totalCost() double
    }

    class Customer {
        -String name
        -Basket basket
        +getBasket() Basket
    }

    class Manager {
        -String name
        -Inventory inventory
        +setBasketCapacity(Basket basket, int newCapacity) boolean
    }

    Item <|-- Bagel
    Item <|-- Coffee
    Item <|-- Filling
    Bagel "1" *-- "0..*" Filling : holds
    Basket "1" o-- "0..*" Item : contains
    Customer "1" *-- "1" Basket : owns
    Manager ..> Basket : changes capacity of
    Manager --> Inventory : manages
    Customer ..> Inventory : checks prices in
```

## Design decisions

- **Inventory is the only place SKUs live.**
- **Capacity can be changed on baskets that already exist.**
- **Fillings are items but not basket items.**
- **A bagel's price is its own price plus its fillings.** 
- **Methods return `boolean` rather than throwing.**
- **Money is stored as `double`.** 

## Build order

`Inventory` (7, 10) --> `Basket` add/remove (1, 2) --> capacity + full (3) --> `Manager` capacity change (4) --> remove missing (5) --> `totalCost` (6) --> `Bagel` fillings (8, 9).
