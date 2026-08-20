```mermaid
classDiagram
    class Shop {
        -Stock map<sku, amount>

        +isInStock() boolean
        +sold(sku) void

    }

    class Basket {
        -int size
        -Array items

        +add(item.type.type) boolean
        +getCost(item.type.type) float
        +delete() boolean
        +totalCost()
        +protected changeSize() ?

    }

    class Manager {
        -name

        +changeBasketCap() void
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
        
        +get()
        +set()
    }

    class Coffee{
        -type

        
        +get()
        +set()
    }

    class Filling{
        -type

        
        +get()
        +set()
    }

    class Customer{
        -name
        -email
        -password?

        +add()
        +seePrice()
        +getReciept()

    }

    Shop o-- Basket : has a

    Customer o-- Basket : has a

    Basket o-- Item : has

    Manager o-- Shop : change values

    Bagel o-- Item: extends
    Coffee o-- Item: extends
    Filling o-- Item: extends

    Bagel o-- Filling: has
    
```
