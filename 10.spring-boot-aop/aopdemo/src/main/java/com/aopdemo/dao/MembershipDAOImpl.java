package com.aopdemo.dao;

import org.springframework.stereotype.Repository;

@Repository
public class MembershipDAOImpl implements MembershipDAO{

    @Override
    public boolean addSillyMember() {
        System.out.println(getClass() + "  addSillyMember()");
        return true;
    }

    @Override
    public void goToSleep() {
        System.out.println(getClass() + "  goToSleep()");
    }
}
