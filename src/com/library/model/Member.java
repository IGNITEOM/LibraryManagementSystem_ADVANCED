package com.library.model;

import java.time.LocalDate;

public class Member {

    private int id;
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String status;
    private LocalDate joinDate;

    public Member() {
    }

    public Member(String memberId,
                  String name,
                  String email,
                  String phone,
                  String address,
                  String status) {

        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.status = status;
        this.joinDate = LocalDate.now();
    }

    public Member(int id,
                  String memberId,
                  String name,
                  String email,
                  String phone,
                  String address,
                  String status,
                  LocalDate joinDate) {

        this.id = id;
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.status = status;
        this.joinDate = joinDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    @Override
    public String toString() {
        return memberId + " - " + name;
    }
}