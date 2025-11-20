package com.aopdemo.dao;

import com.aopdemo.Account;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AccountDAOImpl implements AccountDAO{

    private String name;
    private String serviceCode;

    @Override
    public List<Account> findAccounts() {
        return findAccounts(false);
    }

    @Override
    public List<Account> findAccounts(boolean tripWire) {

        if (tripWire){
            throw new RuntimeException("No soup for you");
        }
        else{
        List<Account> accounts = new ArrayList<>();

        // create accounts
        Account temp1 = new Account("Golf","Silver");
        Account temp2 = new Account("Pang","Gold");
        Account temp3 = new Account("Test","Platinum");

        // add accounts list
        accounts.add(temp1);
        accounts.add(temp2);
        accounts.add(temp3);

        return accounts;
        }
    }

    @Override
    public void addAccount(Account account, boolean vipFlag) {
        System.out.println(getClass() + "  addAccount()");
    }

    @Override
    public boolean doWork() {
        System.out.println(getClass() + "  doWork()");
        return false;
    }

    public String getName() {
        System.out.println(getClass() + "  getName()");
        return name;
    }

    public void setName(String name) {
        System.out.println(getClass() + "  setName()");
        this.name = name;
    }

    public String getServiceCode() {
        System.out.println(getClass() + "  getServiceCode()");
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        System.out.println(getClass() + "  setServiceCode()");
        this.serviceCode = serviceCode;
    }
}
