package com.totebagz.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class PointTransaction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private User user;
    private Integer amount;
    private String description;
    private LocalDateTime createdAt=LocalDateTime.now();
    public PointTransaction() {}
    public PointTransaction(User u,Integer a,String d){user=u;amount=a;description=d;}
    public Long getId(){return id;} public Integer getAmount(){return amount;} public String getDescription(){return description;} public LocalDateTime getCreatedAt(){return createdAt;}
}
