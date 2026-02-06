package org.example.Factory;

import org.example.Enums.AccountType;
import org.example.Strategy.AccountManager;
import org.example.Strategy.CheckingAccountManager;
import  org.example.Strategy.SavingAccountManager;

public final class AccountManagerFactory {

    private AccountManagerFactory() {
        // prevent instantiation
    }

    public static AccountManager getManager(AccountType accountType) {

        if (accountType == null) {
            throw new IllegalArgumentException("AccountType cannot be null");
        }

        switch (accountType) {
            case CHECKING:
                return new CheckingAccountManager();
            case SAVINGS:
                return new SavingAccountManager();
            default:
                throw new IllegalArgumentException(
                        "Unsupported AccountType: " + accountType
                );
        }
    }
}
