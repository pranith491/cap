package com.bickynani.capshop.repository;
import com.bickynani.capshop.model.CapBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BookingRepository extends JpaRepository<CapBooking,Long> { List<CapBooking> findByUserEmailOrderByBookedAtDesc(String userEmail); }
