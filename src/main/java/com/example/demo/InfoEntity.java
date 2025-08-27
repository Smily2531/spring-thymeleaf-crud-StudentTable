package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name="clgdata")
public class InfoEntity {

    @Id
    @Column
    private Integer id;

    @Column
    private String name;

    @Column
    private String branch;

    @Column
    private String city;

    @Column
    private String college;

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
}
