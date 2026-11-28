package com.totebagz.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="users")
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true) private String email;
    @Column(nullable=false) private String name;
    @Column(nullable=false) private String password;
    @Column(nullable=false) private String role = "CUSTOMER";
    @Column(nullable=false) private Integer points = 0;
    private LocalDateTime createdAt = LocalDateTime.now();
    public User() {}
    public User(String name,String email,String password,String role){this.name=name;this.email=email;this.password=password;this.role=role;this.points=0;}
    public Long getId(){return id;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
    public Integer getPoints(){return points;} public void setPoints(Integer v){points=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
