package com.bickynani.capshop.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="cap_bookings")
public class CapBooking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String customerName;
 @Column(nullable=false) private String email;
 @Column(nullable=false) private String userEmail;
 @Column(nullable=false) private String productId;
 @Column(nullable=false) private String productName;
 @Column(nullable=false) private Integer quantity;
 @Column(nullable=false) private Double unitPrice;
 @Column(nullable=false) private Double totalPrice;
 private LocalDateTime bookedAt=LocalDateTime.now();
 public Long getId(){return id;} public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getUserEmail(){return userEmail;} public void setUserEmail(String v){userEmail=v;}
 public String getProductId(){return productId;} public void setProductId(String v){productId=v;}
 public String getProductName(){return productName;} public void setProductName(String v){productName=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
 public Double getUnitPrice(){return unitPrice;} public void setUnitPrice(Double v){unitPrice=v;}
 public Double getTotalPrice(){return totalPrice;} public void setTotalPrice(Double v){totalPrice=v;}
 public LocalDateTime getBookedAt(){return bookedAt;}
}
