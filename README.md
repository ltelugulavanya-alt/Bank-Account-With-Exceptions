# Bank-Account-Exceptions

Java Console-Based Application. A bank account that refuses
overdraft instead of allowing a negative balance.

## Features
- Deposit money
- Withdraw money with insufficient funds check
- Check balance
- Print transaction list
- Custom InsufficientFundsException
- Menu-driven using Scanner

## Classes
- BankAccount - handles deposit, withdraw, balance and transactions
- InsufficientFundsException - thrown when withdraw amount > balance
- Main - menu and user input

## How to run
javac Main.java
java Main

## Sample Output
Enter choice: 1
Enter amount: 500
Money deposited successfully!

Enter choice: 3
Balance: 1500.0

Enter choice: 2
Enter amount: 2000
Insufficient Balance!
