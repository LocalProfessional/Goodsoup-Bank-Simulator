# Bank of Goodsoup Simulator

This is a Java console application that simulates basic checking and loan activity for a small bank. It was developed as a Computer Science 1 project. Requires JDK 14 or later.

## Features

- View the bank's total balance and customer count
- List preloaded checking and loan accounts
- Make deposits and withdrawals from checking accounts
- Issue loans and record loan payments
- Track account balances and transaction counts
- Most importantly, display a soup of the day from a two-week rotation!

## Account Rules

- Withdrawals that exceed the checking balance receive a $25 overdraft fee.
- New loans are added to the customer's balance with a 25% charge.
- Deposits, withdrawals, loans, and payments update the bank's total balance.
- Account numbers and transaction amounts are checked before a transaction is processed.

## Design

`Customer` stores shared customer details and bank-wide totals. `CheckingAccount` and `LoanAccount` extend it with account-specific balances and operations. `GoodsoupBank` contains the menu, sample account data, transaction workflow, and soup rotation. 

The original specifications required all classes and methods to be in one file.

