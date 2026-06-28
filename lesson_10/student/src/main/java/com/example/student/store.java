package com.example.student;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class store {
@Id
private String code;
private String name;
private double price;
public store() {}
public store(String code, String name, double price) {
    this.code = code;
    this.name = name;
    this.price = price;
}
public String getCode() {
    return code;
}
public string getName() {
    return name;
}
public double getPrice() {
    return price;
}
public void setCode(String code) {
    this.code = code;
}
public void setName(String name) {
    this.name = name;
}
public void setPrice(double price) {
    this.price = price;
}
}
