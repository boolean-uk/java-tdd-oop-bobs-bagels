```mermaid
classDiagram
    class Shop might be added later {
        -Stock map<sku, amount>

        +isInStock() boolean
        +sold(sku) void

    }

    class Basket {
        -int size
        -Array items

        +add(item.type.type) boolean make seperate adds?
        +getCost(item.type.type) float
        +delete() boolean
        +totalCost()
        +getBasket() String (what the basket has) 

    }

    class Manager {
        -name

        +changeBasketSize() void
    }

    class Item {
        -sku
        -price
        -varient

        +get()
        +set()

    }

    class Bagel{
        -type
        -could have filling, but this can lead to amount of items being over amount in capacity unless you dont count fillings as items...
        
    }

    class Coffee{
        -type

    }

    class Filling{
        -type
        
    }

    class Customer{
        -name?
        -email?
        -password?

        +getBasket()?

    }


    Customer o-- Basket : has a

    Basket o-- Item : has

    Manager o-- Basket : change values

    Bagel o-- Item: extends
    Coffee o-- Item: extends
    Filling o-- Item: extends

    
```
