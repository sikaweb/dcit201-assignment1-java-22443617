\# DCIT 201 Assignment 1 (Java)



\*\*Name:\*\* Nana Kojo Sika Adu



\*\*Student ID:\*\* 22443617



\*\*Repository:\*\* https://github.com/sikaweb/dcit201-assignment1-java-22443617



\## Question 1: Encapsulation



Run:

```

cd q1-encapsulation

javac \*.java

java WalletTest

```

Output:

```

Valid deposit: true

Invalid deposit: false

Wrong PIN: false

Withdraw 500: true

Transfer 300: true

Transfer to null: false

Transfer to self: false

More than balance: false

Over daily limit: false

Bad new PIN: false

Change PIN: true

Caught: Phone number must be 10 digits starting with 0

Transactions: Ama 3, Kofi 1

Ama Mensah (024\*\*\*\*567): GHS 7200.00

Kofi Boateng (020\*\*\*\*543): GHS 300.00

```

There is no setBalance() because the balance should only change through deposit(), withdraw() and transfer(), which check the rules first. There is no getPin() because the PIN is secret. The wallet only needs to check a PIN, never show it.



If balance were public, any code could change it directly, for example ama.balance = 1000000, or make it negative. This would skip the PIN check, the daily limit and the transaction count.

\## Question 2: Inheritance



Run:

```

cd q2-inheritance

javac \*.java

java VehicleTest

```

Output:

```

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle

Fare for 20 km: GHS 19.00



Reg: GT-5678-23 | Capacity: 4 | A/C: Yes

Fare for 20 km: GHS 48.00



Reg: AS-2468-22 | Capacity: 45 | Company: STC

Fare for 20 km: GHS 50.00



Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes

Fare for 20 km: GHS 75.00



```

Class hierarchy:

```

Vehicle

|-- Trotro

|-- Taxi

|-- IntercityBus

&#x20;   |-- VipBus

```

Compiler error when overriding getRegistrationNumber() in Taxi:

```

Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle

&#x20; overridden method is final

```

The compiler refused because getRegistrationNumber() is declared final in Vehicle. A final method cannot be overridden by any subclass, so Taxi cannot replace it. This makes sure every type of vehicle returns its registration number in the same way.

\## Question 3: Polymorphism



Run:

```

cd q3-polymorphism

javac \*.java

java PayrollTest

```

Output:

```

E001 | Akosua Owusu | Salaried | GHS 4000.00

E002 | Yaw Darko | Hourly | GHS 4375.00

E003 | Efua Sarpong | Commission | GHS 3500.00

E004 | Kwame Asare | Intern | GHS 1200.00

Total payroll: GHS 13075.00

Default bonus: GHS 400.00

15% bonus: GHS 600.00

Akosua Owusu is on a fixed amount

Yaw Darko worked 170.0 hours

Efua Sarpong sold GHS 30000.00

Kwame Asare is on a fixed amount

```

Compile-time polymorphism is shown by the two calculateBonus() methods in Payroll. They have the same name but different parameters, so the compiler chooses which one to use.



Run-time polymorphism is shown by calculatePay() and getRole(), which the subclasses override.



Each employee prints the correct role because Java looks at the actual object while the program is running, not the type of the array. So an Intern stored in an Employee\[] still uses the Intern version of getRole().

\## Question 4: Abstraction



Run:

```

cd q4-abstraction

javac \*.java

java NotificationTest

```

Output:

```

SMS to 0241234567: Lectures start Monday. (GHS 0.05)

SMS to 0209876543: Reminder: the DCIT 201 lab has... (GHS 0.10)

Email to student@st.ug.edu.gh: Your registration is approved. (GHS 0.00)

Push to tok\_abc123456: New grades are available. (GHS 0.00)

FAILED: invalid SMS recipient '12345'

FAILED: invalid Email recipient 'student.name@invalid'

FAILED: invalid Push recipient 'tok\_1'

Total cost: GHS 0.15

\--- Scheduling ---

SMS to 0241234567 scheduled for 2027-01-15 09:00

SMS to 0209876543 scheduled for 2027-01-15 09:00

Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00

```

Compiler error:

```

NotificationTest.java:5: error: Notification is abstract; cannot be instantiated

```

YOUR ANSWER



\## Use of AI tools



I used Claude (an AI assistant). It explained the steps involved in this assignment and helped me with correction of codes or corrected lines of codes I made mistakes in and explained them to me as well.

