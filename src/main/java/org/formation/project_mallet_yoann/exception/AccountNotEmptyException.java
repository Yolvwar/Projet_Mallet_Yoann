package org.formation.project_mallet_yoann.exception;

public class AccountNotEmptyException extends RuntimeException {

    public AccountNotEmptyException() {
        super("Account balance must be zero before deletion");
    }
}
