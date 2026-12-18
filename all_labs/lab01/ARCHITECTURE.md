# Lab 01 Architecture: Hybrid Vehicle

## Diagram

```mermaid
classDiagram
    class GasolineInterface {
        <<interface>>
        +calcGasMPG() double
        +setMilesfromGas(double)
        +setGallonsfromGas(double)
        +setCostperGallon(double)
        +getCostperGallon() double
    }
    class ElectricInterface {
        <<interface>>
        +calcMPGe() double
        +setElectricMiles(double)
        +setTotalkWh(double)
        +setCostperkWh(double)
        +getCostperkWh() double
    }
    class HybridVehicle {
        -MilesfromGas
        -GallonsfromGas
        -ElectricMiles
        -TotalkWh
        -CostperGallon
        -CostperkWh
    }
    class CarRunner {
        +main(String[])
    }
    class HybridVehicleTest
    GasolineInterface <|.. HybridVehicle
    ElectricInterface <|.. HybridVehicle
    CarRunner ..> HybridVehicle : creates and uses
    HybridVehicleTest ..> HybridVehicle : tests
```

## How it fits together

Each interface describes one energy source: gasoline (miles per gallon and fuel cost) and electric (miles per gallon equivalent and electricity cost). `HybridVehicle` implements both, so a single object can be driven as gas-only, electric-only or as an average of the two. `CarRunner` is the entry point that sets values and prints the three scenarios. JUnit tests in `u/` check the public methods.

## Pattern discussion

This lab is about interface-based design rather than a classic Gang of Four pattern. Two ideas matter:

- **Multiple interface implementation.** Java classes can extend only one class but implement many interfaces, so `HybridVehicle` can play two roles without inheriting state from two parents.
- **Interface Segregation.** Gasoline and electric behavior are in separate, small interfaces. Code that only cares about gas cost can depend on `GasolineInterface` alone and never sees the electric methods.

**Trade-off:** the two interfaces share no code, so the cost setters follow the same shape twice. A later refactor could add a common `EnergyCost` interface.
