package com.vaishnavi.gameclub.modal;

import java.util.Objects;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "members")
public class Member {
    @Id
    private String id;
    private String name;
    private String phonenumber;
    private float balance;
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhoneNumber() {
        return phonenumber;
    }
    public void setPhoneNumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }
    public float getBalance() {
        return balance;
    }
    public void setBalance(float balance) {
        this.balance = balance;
    }
    
    public Member(String id, String name, String phonenumber, float balance) {
        this.id = id;
        this.name = name;
        this.phonenumber = phonenumber;
        this.balance = balance;
    }
    public Member() {
    }
    @Override
    public String toString() {
        return "Member [id=" + id + ", name=" + name + ", phonenumber=" + phonenumber + ", balance=" + balance
                + ", getId()=" + getId() + ", getName()=" + getName() + ", getPhoneNumber()=" + getPhoneNumber()
                + ", getBalance()=" + getBalance() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
                + ", toString()=" + super.toString() + "]";
    }
    
  
}
