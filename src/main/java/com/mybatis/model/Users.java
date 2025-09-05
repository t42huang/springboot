package com.mybatis.model;


import jakarta.persistence.*;

@Table(name = "users_tab")
@Entity
public class Users {
    @Column(name = "name")
    private String name;
    @Column(name = "salary")
    private String salary;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "password")
    private String password;
    @Column(name = "brand_name")
    private String brand_name;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getBrand_name() {
        return brand_name;
    }

    public void setBrand_name(String brand_name) {
        this.brand_name = brand_name;
    }

    @Override
    public String toString() {
        return "Users{" +
                "name='" + name + '\'' +
                ", salary='" + salary + '\'' +
                ", id=" + id +
                ", password='" + password + '\'' +
                ", brand_name='" + brand_name + '\'' +
                '}';
    }
}
