# Lab Seatwork: Customizing Coffee Orders

## Problem Statement

A popular coffee shop, "Brewtiful," wants a flexible way to calculate the cost and list the ingredients of customized coffee orders. Customers can choose a basic coffee type, and then add various toppings or flavor shots. The system must allow for any combination of additions.

### Key Requirements

- **Core component:** A basic coffee (for example, Espresso or Black Coffee) with a base cost.
- **Dynamic enhancements:** Additions such as Milk, Sugar, Caramel Syrup, or Whipped Cream are applied on top of the basic coffee.
- **Combinability:** Customers can combine multiple additions, such as an Espresso with Milk and Caramel.
- **Interface consistency:** Basic coffee and additions share a common interface, so additions can wrap other additions or the base coffee.

## Implementation

- `Coffee` is the shared interface with `getDescription()` and `getCost()`.
- `BlackCoffee` is the concrete component. It costs **&#8369;100.00**.
- `CoffeeDecorator` is an abstract class implementing `Coffee`; it wraps a `Coffee` instance.
- `Milk` adds **&#8369;25.00** and `CaramelSyrup` adds **&#8369;40.00**.
- The PDF names Sugar and Whipped Cream but does not specify their prices. Those decorators accept a price when constructed.

## UML Class Diagram

```mermaid
classDiagram
    class Coffee {
        <<interface>>
        +getDescription() String
        +getCost() double
    }
    class BlackCoffee {
        +getDescription() String
        +getCost() double
    }
    class CoffeeDecorator {
        <<abstract>>
        -wrappedCoffee Coffee
        +CoffeeDecorator(Coffee)
        +getDescription() String
        +getCost() double
    }
    class Milk {
        +Milk(Coffee)
        +getDescription() String
        +getCost() double
    }
    class CaramelSyrup {
        +CaramelSyrup(Coffee)
        +getDescription() String
        +getCost() double
    }
    class Sugar {
        -price double
        +Sugar(Coffee, double)
        +getDescription() String
        +getCost() double
    }
    class WhippedCream {
        -price double
        +WhippedCream(Coffee, double)
        +getDescription() String
        +getCost() double
    }
    Coffee <|.. BlackCoffee
    Coffee <|.. CoffeeDecorator
    CoffeeDecorator <|-- Milk
    CoffeeDecorator <|-- CaramelSyrup
    CoffeeDecorator <|-- Sugar
    CoffeeDecorator <|-- WhippedCream
    CoffeeDecorator o-- Coffee : wraps
```

## Project Structure

```text
src/
  Coffee.java
  BlackCoffee.java
  CoffeeDecorator.java
  Milk.java
  CaramelSyrup.java
  Sugar.java
  WhippedCream.java
  CoffeeShop.java
```

## Run

From the project directory:

```bash
javac -d out src/*.java
java -cp out CoffeeShop
```

The example order in `CoffeeShop` wraps Black Coffee with Milk and Caramel Syrup.

