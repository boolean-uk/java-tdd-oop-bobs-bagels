```mermaid
classDiagram
    class Inventory {
        -Stock map<sku, Obejct[]>

        +getPrice()
        +getVarient()
        +getName()
        +getDiscountCondition()
        +getDiscount()

    }

    class Stock {
        hasItem(String sku)
        getPrice(String sku)
        getVarient(String sku)
        getName(String sku)
        getDiscountCondition(String sku)
        etDiscount(String sku)
    }

    class Basket {
        -int size
        -Array items
        -Inventory inventory

        +Basket(Inventory)
        +addBagel(Bagel) void
        +addFilling(sku) void
        +addCoffee(sku) void
        +costOf(sku) float
        +removeItem(sku) boolean
        +totalCost()
        +getBasket() String (what the basket has) 

    }

    class Manager {
        -name

        +changeBasketSize() void
    }

    class Item {
        -price
        -sku
        -varient
        -name
        -discountCondition
        -discount
        -inventory

        +getters()

    }

    class Bagel{
        -type
        -fillings
        -totalPrice

        +addFilling() void
        +removeFilling() void
        +getPrice() float
        +getSize() int
        
    }

    class Coffee{
        -type

    }

    class Filling{
        -type
        
    }

    class Customer{
        -basket

        +getBasket()

    }


    Customer o-- Basket : has a

    Basket o-- Item : has

    Manager o-- Basket : change values

    Bagel o-- Item: extends
    Coffee o-- Item: extends
    Filling o-- Item: extends
    Bagel o-- Filling: has

    Item o-- Stock: uses
    Basket o-- Stock: uses

    Inventory o-- Stock: implements

    
```
