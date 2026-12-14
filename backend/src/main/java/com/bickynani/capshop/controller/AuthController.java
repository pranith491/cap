package com.bickynani.capshop.controller;
import com.bickynani.capshop.model.ShopUser;
import com.bickynani.capshop.repository.UserRepository;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthController(UserRepository users, PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody Map<String,String> body){
  String name=body.getOrDefault("name","").trim(), email=body.getOrDefault("email","").trim().toLowerCase(), password=body.getOrDefault("password","");
  if(name.isBlank()||email.isBlank()||password.length()<6) return ResponseEntity.badRequest().body(Map.of("message","Enter name, valid email and password (minimum 6 characters)."));
  if(users.existsByEmail(email)) return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message","This email is already registered. Please login."));
  ShopUser u=new ShopUser();u.setName(name);u.setEmail(email);u.setPassword(encoder.encode(password));users.save(u);
  return ResponseEntity.ok(Map.of("message","Account created successfully.","name",u.getName(),"email",u.getEmail()));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
  String email=body.getOrDefault("email","").trim().toLowerCase(), password=body.getOrDefault("password","");
  return users.findByEmail(email).filter(u->encoder.matches(password,u.getPassword()))
   .<ResponseEntity<?>>map(u->ResponseEntity.ok(Map.of("message","Login successful.","name",u.getName(),"email",u.getEmail())))
   .orElseGet(()->ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message","Incorrect email or password.")));
 }
}
