

# dcit201-assignment1-java-22447916
# question1
# Mobile Money Wallet (Encapsulation)#22447916  GBLI CHRSTIAN TETTEH
https://github.com/Christian185651/dcit201-assignment1-java-22447916.git
program did not output anything.
## Why are there no `setBalance()` and `getPin()` methods?
* **No `setBalance()`:** A wallet's balance should never be arbitrarily overwritten; it must only change as the result of valid financial transactions (`deposit`, `withdraw`, or `transfer`). Forcing all balance updates through these methods ensures business rules—such as verifying the user's PIN, rejecting negative amounts, and enforcing the `DAILY_LIMIT`—are always executed and `transactionCount` stays accurate.
* **No `getPin()`:** The PIN is a secret authentication credential. Exposing it via a getter allows external classes, logs, or UI components to read and potentially leak the user's PIN. Authentication should happen inside the class by passing a candidate PIN into methods like `withdraw()` or `changePin()` for internal verification.

## What could go wrong if `balance` were `public`?
If `balance` were declared `public`, any external code could directly modify it (e.g., `wallet.balance = 999999.99;` or `wallet.balance = -500.00;`), leading to severe security and data integrity failures:
1. **Fraud and Money Creation:** Users or malicious code could inflate their balance without depositing real funds.
2. **Negative Balances:** Code could subtract more money than the account holds, causing overdrafts.
3. **Bypassed Security & Limits:** Funds could be deducted without PIN authentication or beyond the `GHS 5000.00` daily withdrawal cap.
4. **Broken Audit Trails:** Direct modifications would bypass `transactionCount` and `withdrawnToday`, leaving no record that a transaction occurred.


i used AI to help me understand how to implementations of the instructions from the question aside the encapsulation concept.

question 2
# DCIT 201 Java Assignment 1

Name: Gbli Christian Tetteh
Student ID: 22447916

## Question: Vehicle Inheritance System

### Description

This Java program demonstrates inheritance, polymorphism,
encapsulation, method overriding, and the final keyword.

The program implements four types of vehicles:

1. Trotro
2. Taxi
3. IntercityBus
4. VipBus

Each vehicle calculates its fare differently.

## How to Run

 1.Open a terminal in the project folder and  Compile the Java files using

```bash
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java
```

2. Run the program using:

```bash
java VehicleTest
```

## Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Circle
Fare for 20 km: GHS 21.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-4321-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-9876-24 | Capacity: 50 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

## Class Hierarchy

```text
                 Vehicle
                    |
          +---------+----------+
          |         |          |
        Trotro     Taxi    IntercityBus
                               |
                             VipBus
```

## Attempting to Override getRegistrationNumber()

The Vehicle class declares the method:

```java
public final String getRegistrationNumber() {
    return registrationNumber;
}
```

I attempted to override the method in the Taxi class:

```java
@Override
public String getRegistrationNumber() {
    return "NEW-REG";
}
```


# Compiler Error
```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

### Explaning the compilation error.

The error occurs because the getRegistrationNumber()
method is declared final in the Vehicle class.

In Java, a final method cannot be overridden
by a subclass.

Therefore, Taxi can inherit and use the method,
but it cannot provide a different implementation.

The final keyword ensures that the original
method implementation remains unchanged.

After demonstrating the error, the attempted
override was removed so the program could compile.
##

## Q3:Polymorphism
# Compile-Time Polymorphism

##Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The methods are: 
## calculateBonus(Employee e)
calculateBonus(Employee e, double percent)

Both methods have the same name but different parameter lists.
The first method calculates a default bonus of 10%, while the second allows a specified percentage.
Java determines which method to execute at compile time based on the arguments supplied.

## Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The subclasses HourlyEmployee and CommissionEmployee override the calculatePay() method.

The subclasses HourlyEmployee, CommissionEmployee, and Intern override the getRole() method.


## For example:Employee e = new HourlyEmployee("Kofi", "H001", 20, 180);

## System.out.println(e.calculatePay());
Although e is declared as an Employee reference, Java executes the calculatePay() method belonging to HourlyEmployee.
This happens because Java determines the appropriate overridden method at runtime based on the actual object.

## Why Each Employee Displays the Correct Role

The employees are stored in an array declared as:Employee[] staff;
However, the array contains objects belonging to different subclasses.
When the following statement executes:System.out.println(e);
Java calls the inherited toString() method.
Inside toString(), the method:getRole() is called.

Because getRole() is overridden in the subclasses, Java executes the version belonging to the actual object.

For example:

An Employee object displays "Salaried".
An HourlyEmployee object displays "Hourly".
A CommissionEmployee object displays "Commission".
An Intern object displays "Intern".

This demonstrates dynamic method dispatch, which is an important feature of run-time polymorphism.

## How to Run in OneCompiler


Open your Java compiler.
If the compiler supports multiple files, create the six Java files shown above.
Make sure the main class is PayrollTest.
Run PayrollTest.java.

Alternatively: You can paste all six classes into one file.

In that case, keep PayrollTest as the only public class and name the file PayrollTest.java.

# Note: Pattern matching with instanceof requires Java 16 or later.

# program output
===== STAFF PAYROLL =====
Staff ID: S001, Name: Ama, Role: Salaried, Pay: GHS 3000.00
Staff ID: H001, Name: Kofi, Role: Hourly, Pay: GHS 3800.00
Staff ID: C001, Name: Akosua, Role: Commission, Pay: GHS 2500.00
Staff ID: I001, Name: Yaw, Role: Intern, Pay: GHS 1200.00

Total Payroll: GHS 10500.0

===== BONUS =====
10% Bonus: GHS 300.0
20% Bonus: GHS 600.0

===== EMPLOYEE DESCRIPTION =====
Ama is on a fixed amount.
Kofi worked 180.0 hours.
Akosua sold GHS 10000.0
Yaw is on a fixed amount.

## q4-Abstraction
## code output
=== SENDING NOTIFICATIONS ===
SMS sent to 0241234567 | Message: Your examination timetable is ... | Cost: GHS 0.05
SMS sent to 0551234567 | Message: Important faculty announcement.... | Cost: GHS 0.10
Email sent to student@gmail.com | Message: Your results have been publis... | Cost: GHS 0.00
Push sent to tok_12345678 | Message: New notification available. | Cost: GHS 0.00
Failed: Invalid recipient 12345

Total Cost: GHS 0.15

=== SCHEDULING NOTIFICATIONS ===
SMS scheduled for 2026-12-30 10:00
SMS scheduled for 2026-12-30 10:00
Email scheduled for 2026-12-30 10:00


## Consider this statement:

Notification n = new Notification(
    "0241234567",
    "Hello Student"
);

## Compiler error:

## Notification is abstract; cannot be instantiated
#Notification is declared as an abstract class.
## An abstract class cannot be instantiated directly because it represents a general concept rather than a complete implementation.

## The class also contains abstract methods:
#getChannel()
#isValidRecipient()
#getCost()
These methods must be implemented by concrete subclasses.
#Therefore, we must create objects using subclasses such as:

Notification n = new SmsNotification(
    "0241234567",
    "Hello Student"
);

This is valid because SmsNotification provides implementations for all the abstract methods.

## Why is Notification an abstract class
Notification is an abstract class because all notification types share common attributes and behaviour.
## These include:
Recipient
Message
Constructor
Getters
Sending procedure

However, each notification type has different rules for validation, channel identification, and cost calculation.
An abstract class allows us to share common code while requiring subclasses to implement their specific behaviour.

## Why is Schedulable an interface?
Schedulable is an interface because scheduling is an additional capability that only some notifications support.
## For example:

SMS supports scheduling.
Email supports scheduling.
Push does not support scheduling.

Using an interface allows only the appropriate classes to implement the scheduling functionality.

## How to Run in OneCompiler

Create separate files for all seven Java classes, including NotificationTest.java, and run NotificationTest.
If the compiler requires Main.java, rename NotificationTest to Main and save the main class as Main.java.