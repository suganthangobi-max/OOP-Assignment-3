# OOP Assignment 3: Car Ride Booking System GUI

A basic Java Swing program built on the classes from Assignment 2.

## Features
* Calculate the fare for a Sedan or SUV
* Book a ride and pay from the wallet
* Top up the wallet
* Messages for invalid distance or failed booking

## Polymorphism
`SedanCar` and `SUVCar` override `calculateFare()`. In `RideGUI.java`, a `Car` variable holds either object and the method is called when a button is clicked.

## Files
| File | Purpose |
|---|---|
| RideGUI.java | GUI window and button events (run this) |
| Car.java | Base class |
| SedanCar.java, SUVCar.java | Subclasses |
| RideFare.java | Fare interface |
| Driver.java, Passenger.java, RideBooking.java | Booking classes |
| Main.java | Console version from Assignment 2 |

## How to Run
Requires Java JDK 17 or later.

```
javac *.java
java RideGUI
```
