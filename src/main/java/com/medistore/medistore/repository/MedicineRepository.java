package com.medistore.medistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medistore.medistore.entity.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long>{
	
	

}
