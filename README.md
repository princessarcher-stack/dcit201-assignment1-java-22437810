# DCIT 201 — Assignment 1 (Java OOP)

**Name:** Princess Abena Pokua Archer (Princess Archer)  
**Student ID:** 22437810  
**Course:** DCIT 201

## Structure
- `src/q1-encapsulation/` — `MoMoWallet.java`, `WalletTest.java`
- `src/q2-inheritance/` — `Vehicle.java`, `Trotro.java`, `Taxi.java`, `IntercityBus.java`, `VipBus.java`, `VehicleTest.java`
- `src/q3-polymorphism/` — `Employee.java`, `HourlyEmployee.java`, `CommissionEmployee.java`, `Intern.java`, `Payroll.java`, `PayrollTest.java`
- `src/q4-abstraction/` — `Schedulable.java`, `Notification.java`, `SmsNotification.java`, `EmailNotification.java`, `PushNotification.java`, `NotificationService.java`, `NotificationTest.java`

## Reflection Questions

### Q1: Encapsulation
1. **Why is `pin` never returned by a getter, and why is there no `setBalance()`?**  
   Exposing `getPin()` leaks credentials to any caller, and providing `setBalance()` bypasses validation, daily withdrawal limits, and transaction counting. State changes must go through `deposit()`, `withdraw()`, `transfer()`, and `changePin()`.
2. **How does `transfer()` preserve encapsulation?**  
   It delegates debit validation, PIN checks, and daily-limit tracking to `withdraw()` on the source wallet, then updates the recipient's balance and transaction count only after the withdrawal succeeds.

### Q2: Inheritance
1. **Why is `getRegistrationNumber()` marked `final`?**  
   A vehicle's registration plate identifies that specific record and should not be altered or redefined by subclasses.
2. **Why is `baseFare` `protected` while `registrationNumber` and `capacity` are `private`?**  
   Subclasses need `baseFare` to compute adjusted fares, whereas `registrationNumber` and `capacity` are invariants that should remain inaccessible outside `Vehicle`.

### Q3: Polymorphism
1. **Compile-time vs. runtime polymorphism in `Payroll`:**  
   `Payroll.calculateBonus(Employee)` and `Payroll.calculateBonus(Employee, double)` are overloaded (compile-time). Calling `e.calculatePay()` and `e.getRole()` on an `Employee[]` array dispatches dynamically at runtime to `HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`.
2. **Why does `Employee.toString()` call `getRole()` and `calculatePay()`?**  
   Virtual dispatch ensures polymorphic subclasses display their own role label and computed pay instead of the base class defaults.

### Q4: Abstraction
1. **Abstract class (`Notification`) vs. interface (`Schedulable`):**  
   `Notification` holds shared state (`recipient`, `message`), enforces the `send()` template, and requires channel-specific hooks. `Schedulable` represents an optional capability so only SMS and Email implement `schedule()`, while `PushNotification` does not.
2. **Why is `send()` `final`?**  
   It guarantees every notification validates its recipient and formats output consistently before delegating channel details to subclasses.