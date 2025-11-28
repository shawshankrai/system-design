package main.java.com.example.parkinglot.account;

import main.java.com.example.parkinglot.common.AccountStatus;
import main.java.com.example.parkinglot.common.Person;

public abstract class account {
    private String userName;
    private String password;
    private Person person;
    private AccountStatus status;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public abstract boolean resetPassword();
}
