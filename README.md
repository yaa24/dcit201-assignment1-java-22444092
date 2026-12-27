# DCIT 201 — Programming I (Java) — Assignment 1

- **Name:** NANA YAA BOADIWAA ATAKORA
- **Student ID:** 22444092
- **GitHub Repository:** https://github.com<yaa24>/dcit201-assignment1-java-22444092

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
*(To be completed)*

---

## Question 3 — Polymorphism (`q3-polymorphism`)
*(To be completed)*

---

## Question 4 — Abstraction (`q4-abstraction`)
*(To be completed)*

---

## AI Disclosure
I used an AI tool to undersatnd certain OOP cocepts better, to double-check Java syntax rules, clarify assignment requirements and Markdown formatting for this README.