package com.tnsif.mallManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.mallManagement.Entity.Mall;

public interface MallRepo extends JpaRepository<Mall, Integer> {
}
