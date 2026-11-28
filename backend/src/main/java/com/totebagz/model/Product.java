package com.totebagz.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(length=2000) private String description;
    @Column(nullable=false) private Long price;
    @Column(nullable=false) private Integer stock = 0;
    private String category;
    private String imageUrl;
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();
    public Product() {}
    public Product(String n,String d,Long p,Integer s,String c,String img){name=n;description=d;price=p;stock=s;category=c;imageUrl=img;active=true;}
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public Long getPrice(){return price;} public void setPrice(Long v){price=v;}
    public Integer getStock(){return stock;} public void setStock(Integer v){stock=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
