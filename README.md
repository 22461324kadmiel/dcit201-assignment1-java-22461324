# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Full name:** Tornyo Kadmiel Elikem
**Student ID:** 22461324
**Repository:** https://github.com/YOUR-USERNAME/dcit201-assignment1-java-22461324

## How to run

Each question runs on its own. Open a terminal in the main folder, go into the question's folder, compile and run.

**Question 1**
```
cd q1-encapsulation
javac *.java
java WalletTest
```

**Question 2**
```
cd q2-inheritance
javac *.java
java VehicleTest
```

**Question 3**
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Question 4**
```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation (Mobile Money Wallet)

### Output
```
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
More than balance: false
Over daily limit: false
Transfer to self: false
Transfer to null: false
PIN change, wrong old PIN: false
PIN change, bad new PIN: false
PIN change: true
Old PIN after change: false
New PIN after change: true
Caught: Invalid phone number
Caught: PIN must be 4 digits
Ama Mensah phone: 0241234567
Balance: 6400.0
Transactions: 4
Ama Mensah (024****567): GHS 6400.00
Kofi Boateng (020****543): GHS 500.00
```

### Why there is no setBalance() or getPin()
There is no `setBalance()` because it would let any code change the money without checks. The balance should only change through `deposit()`, `withdraw()` and `transfer()`, which enforce the rules. There is no `getPin()` because other code never needs to see the PIN; the wallet checks it itself.

If `balance` were public, any code could set it to any value, even a negative one. That would skip the PIN, the balance check, the daily limit and the transaction count.

## Question 2: Inheritance (Transport Fares)

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GW-1357-25 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 120.00
```

### Class hierarchy
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Compiler error when overriding getRegistrationNumber() in Taxi
```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    }    public String getRegistrationNumber() {
                       ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so subclasses such as `Taxi` are not allowed to override it. This makes sure every vehicle returns its registration number in the same way.

## Question 3: Polymorphism (Staff Payroll)

### Output
```
S001 | Ama Owusu | Salaried | GHS 3000.00
S002 | Kwame Asante | Hourly | GHS 3500.00
S003 | Efua Boateng | Commission | GHS 2500.00
S004 | Yaw Mensah | Intern | GHS 1200.00
Total payroll: GHS 10200.00
Bonus (10%): GHS 300.00
Bonus (15%): GHS 450.00
Ama Owusu is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Boateng sold GHS 10000.00
Yaw Mensah is on a fixed amount
```

### Compile-time and run-time polymorphism
**Compile-time polymorphism** is shown by the two overloaded methods in `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. Java chooses between them from the arguments when the code is compiled.

**Run-time polymorphism** is shown by the overriding of `calculatePay()` and `getRole()` in the subclasses. The calls in `toString()` and `totalPayroll()` run the version that belongs to each object.

### Why each employee prints the correct role
Although the array type is `Employee[]`, each element is still an object of its own class. While the program runs, Java chooses the overridden method based on the actual object, not the array type.

## Question 4: Abstraction (Student Notification Service)

### Output
```
SMS to 0241234567: Lectures resume on Monday. | Cost: GHS 0.05
SMS to 0209876543: Exams begin soon. Exams begin ... | Cost: GHS 0.10
Email to student@example.com: Your results have been publish... | Cost: GHS 0.00
Push to tok_abc12345: New assignment posted. | Cost: GHS 0.00
FAILED: invalid SMS recipient 12345
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 08:00
SMS to 0209876543 scheduled for 2027-01-10 08:00
Email to student@example.com scheduled for 2027-01-10 08:00
```

### Compiler error when creating new Notification(...)
```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract, so Java does not allow an object to be created from it. It has methods with no body, so a subclass such as `SmsNotification` must be created instead.

### Why Notification is an abstract class and Schedulable is an interface
`Notification` is an abstract class because all channels are kinds of notification that share fields, a constructor, getters and the `send()` method, while each must supply its own channel, validation and cost.

`Schedulable` is an interface because it only describes an ability that some channels have. SMS and email implement it, but push notifications do not.

## AI tool statement

I used Claude (an AI tool by Anthropic). It explained the setup, terminal and GitHub steps, and helped me test programs for all four questions and helped me fix errors. I created the files, compiled and ran the programs on my computer and collected the outputs and compiler errors.
