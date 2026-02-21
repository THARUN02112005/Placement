package oopsinjava.StaticExample;

public class Account {
    int accountNo;
    static int totalAccounts;

    Account() {
        totalAccounts++;
        accountNo = totalAccounts;
    }

    static void showTotalAccount() {
        System.out.println("Total account: " + totalAccounts);
    }
}


class StaticExample {
    public static void main(String[] args) {
        new Account();
        new Account();
        new Account();
        new Account();
        Account.showTotalAccount();
    }
}
