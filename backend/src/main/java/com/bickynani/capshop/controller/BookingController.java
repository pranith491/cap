package com.bickynani.capshop.controller;
import com.bickynani.capshop.model.CapBooking;
import com.bickynani.capshop.repository.BookingRepository;
import com.bickynani.capshop.repository.UserRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingRepository bookings; private final UserRepository users;
 public BookingController(BookingRepository bookings, UserRepository users){this.bookings=bookings;this.users=users;}
 @PostMapping public ResponseEntity<?> create(@RequestBody Map<String,Object> body){
  String name=String.valueOf(body.getOrDefault("customerName","")).trim();
  String email=String.valueOf(body.getOrDefault("email","")).trim().toLowerCase();
  String userEmail=String.valueOf(body.getOrDefault("userEmail","")).trim().toLowerCase();
  String productId=String.valueOf(body.getOrDefault("productId",""));
  String productName=String.valueOf(body.getOrDefault("productName",""));
  int quantity;
  double unitPrice;
  try { quantity=Integer.parseInt(String.valueOf(body.get("quantity"))); unitPrice=Double.parseDouble(String.valueOf(body.get("unitPrice"))); }
  catch(Exception ex){return ResponseEntity.badRequest().body(Map.of("message","Invalid quantity or price."));}
  if(name.isBlank()||email.isBlank()||productName.isBlank()||quantity<1||quantity>10||unitPrice<=0)
   return ResponseEntity.badRequest().body(Map.of("message","Please enter valid booking details."));
  if(!users.existsByEmail(userEmail)) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message","Please create an account or login first."));
  CapBooking b=new CapBooking();b.setCustomerName(name);b.setEmail(email);b.setUserEmail(userEmail);b.setProductId(productId);
  b.setProductName(productName);b.setQuantity(quantity);b.setUnitPrice(unitPrice);b.setTotalPrice(quantity*unitPrice);
  bookings.save(b);
  return ResponseEntity.ok(Map.of("message","Booking saved successfully.","id",b.getId(),"totalPrice",b.getTotalPrice()));
 }
 @GetMapping public Object myBookings(@RequestParam String email){
  return bookings.findByUserEmailOrderByBookedAtDesc(email.toLowerCase());
 }
}
