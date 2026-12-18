# E-Wallet System

A Java console simulation for creating accounts, depositing and withdrawing funds, transferring between users, and viewing transaction history.

The application keeps accounts in memory until the process exits. Use fictional names, disposable passwords, and sample amounts only. This learning project uses `double` balances and stores credentials in memory. It is unsuitable for real money or real account data.

## Run locally

From the repository root, use a JDK 21 installation with `java` and `javac` on your path.

```sh
javac -encoding UTF-8 -d out -sourcepath src src/Ewallet/Main.java
java -cp out Ewallet.Main
```

Choose **2** to create an account. Create a second account, then choose **1** to sign in to the first. Deposit 100 units, transfer 35 to the second account, and check both balances. You should see 65 in the first account and 35 in the second.

## Verify a transfer

```sh
javac -encoding UTF-8 -d out -sourcepath src test/WalletChecks.java
java -cp out WalletChecks
```

The checks run in a fresh process. They cover duplicate usernames, deposits, a successful transfer, insufficient funds, and the resulting balances.

## How the code fits together

| Class | Responsibility |
| --- | --- |
| [ApplicationServiceImpl](src/Ewallet/service/impl/ApplicationServiceImpl.java) | Reads console input and presents the menu. |
| [ValidationServiceImpl](src/Ewallet/service/impl/ValidationServiceImpl.java) | Validates user input. |
| [AccountServiceImpl](src/Ewallet/service/impl/AccountServiceImpl.java) | Looks up accounts, updates balances, and records transactions. |
| [WalletSystem](src/Ewallet/model/WalletSystem.java) | Holds accounts for the current process. |

[Ahmed Gammal](https://github.com/Ahmedgammal00)
