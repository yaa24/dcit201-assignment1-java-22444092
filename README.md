# DCIT 201 — Programming I (Java) — Assignment 1

- **Name:** NANA YAA BOADIWAA ATAKORA
- **Student ID:** 22444092
- **GitHub Repository:** https://github.com/yaa24/dcit201-assignment1-java-22444092


---

## How to Compile and Run

From each question folder (`q1-encapsulation`, `q2-inheritance`, `q3-polymorphism`, `q4-abstraction`):

```bash
javac *.java
java <TestClassName>
```

---

## Question 1 — Encapsulation (`q1-encapsulation`)

### Terminal Output
```text
=== 1. Valid and Invalid Deposits ===
Make a deposit of GHS 2500 into wallet1: true
Make a deposit of GHS -60 into wallet1 (invalid): false
Make a deposit of GHS 0 into wallet1 (invalid): false

=== 2. Withdrawal with Wrong PIN ===
Withdraw GHS 140 with wrong PIN: false

=== 3. Valid Withdrawal ===
Withdraw GHS 550 with correct PIN: true

=== 4. Transfer Between Wallets ===
Transfer GHS 640 from wallet1 to wallet2: true

=== 5. Withdrawal Exceeding Balance ===
Withdraw GHS 3000 (exceeds balance): false

=== 6. Withdrawal Exceeding Daily Limit ===
Withdraw GHS 4500 (exceeds 5000 daily limit): false

=== 7. Changing PIN ===
Change PIN with wrong initial PIN: false
Change PIN with correct initial PIN: true
Withdraw GHS 100 using updated PIN: true

=== 8. Invalid Phone Number Exception ===
Caught expected error: Invalid phone number!! Phone number must be 10 digits and start with 0.

=== 9. Final Wallet States ===
Wallet 1: Konadu Appiah (020****672): GHS 7210.00 | Transactions: 5
Wallet 2: Sarfoa Adu (050****978): GHS 640.00 | Transactions: 1
```

### Written Explanation
Why setBalance() and getPin() are not included:
The setBalance() method is excluded to ensure that the wallet balance cannot be changed directly by other classes. Instead, all balance changes must be made through deposit(), withdraw(), and transfer(), which validate the amounts, confirm the PIN, apply daily transaction limits, and update the transaction count. Similarly, the getPin() method is also excluded to prevent external classes from retrieving or displaying the user's PIN. The PIN is only checked internally.

- What could go wrong if balance were public:
If the balance were public, other parts of the program could modify it freely. For instance, a person could set the balance to a negative amount, increase money without making a deposit, or make a withdrawal without entering a PIN. This would also allow users to bypass the GHS 5,000 daily limit and make transactions without updating the transaction records.


---

## Question 2 — Inheritance (`q2-inheritance`)

### Class Hierarchy
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Terminal Output
```text
=== Transport Vehicle Fare Breakdown (20.0 km trip) ===

Reg: GB-7866-20 | Route: Adenta - Lapaz | Capacity: 20 seats | Base Fare: GHS 15.00 | Type: Trotro | Mate: Kofi
Fare for 20 km: GHS 25.00

Reg: GT-5430-22 | Route: Dodowa - Airport | Capacity: 4 seats | Base Fare: GHS 18.00 | Type: Taxi | Metered: Yes
Fare for 20 km: GHS 68.00

Reg: GZ-7790-24 | Route: Dansoman - Oyarifa | Capacity: 4 seats | Base Fare: GHS 20.00 | Type: Taxi | Metered: No
Fare for 20 km: GHS 60.00

Reg: GE-3041-23 | Route: Accra - Cape Coast | Capacity: 45 seats | Base Fare: GHS 50.00 | Type: Intercity Bus (AC)
Fare for 20 km: GHS 88.80

Reg: GN-9901-24 | Route: Accra - Tamale | Capacity: 30 seats | Base Fare: GHS 650.00 | Type: Intercity Bus (AC) | Class: VIP | Wi-Fi: Available
Fare for 20 km: GHS 823.80

PS C:\Users\nanay\OneDrive\Documents\DCIT201\DCIT201 ASSIGNMENT\dcit201-assignment1-java-22444092\q2-inheritance>

```

### Compiler Error When Overriding `getRegistrationNumber()`
When attempting to override `getRegistrationNumber()` inside `Taxi`, the Java compiler stops with the following error:
```text
Taxi.java:33: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error
PS C:\Users\nanay\OneDrive\Documents\DCIT201\DCIT201 ASSIGNMENT\dcit201-assignment1-java-22444092\q2-inheritance> 

```

**Explanation:** In `Vehicle`, `getRegistrationNumber()` is marked as `final`, which prevents any subclass from overriding or changing it. This ensures that a vehicle's registration number cannot be changed by subclasses.


---

## Question 3 — Polymorphism (`q3-polymorphism`)

### Terminal Output
=== 1. Staff Payroll Summary ===
Nana Abena Owusu (EMP-101) - Employee | Pay: GHS 5200.00
Kwabena Frimpong (EMP-102) - Hourly Employee | Pay: GHS 4837.50
Christine Mensah (EMP-103) - Commission Employee | Pay: GHS 26652.00
Asantewaa Amoateng (INT-201) - Intern (University of Ghana) | Pay: GHS 1350.00

=== 2. Total Monthly Payroll ===
Total Payroll: GHS 38039.50

=== 3. Overloaded Bonus Calculations ===
10% bonus for Kwabena Frimpong: GHS 483.75
10% + GHS 500 fixed bonus for Christine Mensah: GHS 3165.20

=== 4. Detailed Employee Descriptions ===
Nana Abena Owusu is a Salaried Staff with a base pay of GHS 5200.00.
Kwabena Frimpong is an Hourly Staff working 85.0 hrs at GHS 45.00/hr.
Christine Mensah is a Commission Staff with GHS 18000.00 in sales (20% rate).
Asantewaa Amoateng is an Intern from University of Ghana receiving a GHS 1350.00 stipend.
PS C:\Users\nanay\OneDrive\Documents\DCIT201\DCIT201 ASSIGNMENT\dcit201-assignment1-java-22444092\q3-polymorphism> 

**Explanation:** 
•	Compile-time vs. Run-time Polymorphism:
Compile-time polymorphism (method overloading) is demonstrated by the two calculateBonus() methods in Payroll, which have the same method name but accept different numbers of parameters ((Employee, double) vs. (Employee, double, double)). Java determines which one to execute during compilation based on the arguments supplied. Run-time polymorphism (method overriding) occurs when HourlyEmployee, CommissionEmployee, and Intern provide their own implementations of calculatePay() and getRole() inherited from the Employee superclass.

•	How Dynamic Dispatch Works on e.calculatePay():
In totalPayroll(Employee[]), all elements are saved as Employee references, even though they represent objects from different subclasses. When e.calculatePay() is invoked, the JVM determines the object's actual type and calls the corresponding overridden calculatePay() method from that subclass instead of the one defined in the Employee parent class.


---

## Question 4 — Abstraction (`q4-abstraction`)

### Terminal Output
=== 1. Scheduling Notifications ===
SMS scheduled for 2026-12-30 10:00 AM to 0249977643
Email scheduled for 2026-12-30 10:00 AM to nanayaa@st.ug.edu.gh
Email scheduled for 2026-12-30 10:00 AM to nanaboadiwaa.com
SMS scheduled for 2026-12-30 10:00 AM to 0501234567

=== 2. Sending All Notifications ===
[SMS] To: 0249977643 | Message: Your DCIT 201 grade has been posted on Sakai.
[EMAIL] To: nanayaa@st.ug.edu.gh | Subject: Assignment Receipt | Body: Your Assignment 2 submission was received.
[PUSH: UG Mobile] To: device-token-7801 | Alert: Reminder: Online class starts in 18 minutes.
Failed to send: Invalid recipient (nanaboadiwaa.com)
[SMS] To: 0501234567 | Message: Dear Student, please ensure that your DCIT 201 Assignment 1 is complete and that all Java files compile successfully without package statements. Remember to upl...

=== 3. Delivery & Schedule Status Check ===
SMS 1 sent? true | Scheduled? true
Email 1 sent? true | Scheduled? true
Push 1 sent? true (Not Schedulable)
Bad Email sent? false
Long SMS sent? true
PS C:\Users\nanay\OneDrive\Documents\DCIT201\DCIT201 ASSIGNMENT\dcit201-assignment1-java-22444092\q4-abstraction> 

### Written Explanation
- **Compiler Error When Instantiating `Notification`:**  
  Trying to execute `new Notification("0241234567", "Hi")` stops compilation with the following error:
  ```text
  NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
          Notification test = new Notification("0241234567", "Hi");
                              ^
  1 error
  ```
  Because `Notification` is marked as `abstract` and declares unimplemented abstract methods (`validateRecipient()` and `deliver()`), Java does not allow creating an instance of it directly.

- **Why `Notification` is an Abstract Class While `Schedulable` is an Interface:**  
  Notification is designed as an abstract class because all notification types share similar properties (recipient, message, sent), constructor, and final send() method. This creates an "is-a" relationship. However, Schedulable is an interface because it represents an additional "can-do" feature that is only required by specific subclasses, namely SmsNotification and EmailNotification. PushNotification does not implement this interface since it is designed to send notifications immediately.

---

## AI Disclosure

I used an AI tool to better understand certain OOP concepts, verify Java syntax rules, clarify assignment requirements, and improve the Markdown formatting of this README.