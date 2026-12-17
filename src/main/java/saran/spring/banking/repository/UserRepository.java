package saran.spring.banking.repository;

import org.springframework.data (http://org.springframework.data/).jpa.repository.JpaRepository;
import saran.spring.banking.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
