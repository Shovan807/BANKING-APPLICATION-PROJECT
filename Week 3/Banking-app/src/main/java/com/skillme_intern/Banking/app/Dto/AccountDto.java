package com.skillme_intern.Banking.app.Dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class AccountDto {
    @Id
    @GeneratedValue
    private String accountId;
    private  String name;
    private double balance;

}

