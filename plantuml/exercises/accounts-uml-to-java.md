# Chapter 3, Question 1

```java
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        // ...
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        // ...
        throw new UnsupportedOperationException();
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public boolean withdraw(double amount) {
        // ...
        throw new UnsupportedOperationException();
    }

    @Override
    public void addInterest() {
        // ...
    }
}
```
