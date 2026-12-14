package com.bickynani.capshop.repository;
import com.bickynani.capshop.model.ShopUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<ShopUser,Long> { Optional<ShopUser> findByEmail(String email); boolean existsByEmail(String email); }
