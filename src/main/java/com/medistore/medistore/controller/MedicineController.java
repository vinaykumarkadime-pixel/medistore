package com.medistore.medistore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.medistore.medistore.dto.MedicineDTO;
import com.medistore.medistore.entity.Medicine;
import com.medistore.medistore.service.MedicineService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/medicines")


public class MedicineController {
	
	@Autowired
	private MedicineService medicineService;
	
//	@PostMapping
//	public ResponseEntity<Medicine> addMedicine(@Valid@RequestBody MedicineDTO medicinedto){
//		
//		Medicine savedMedicine = medicineService.addMedicine(medicinedto);
//		
//		return new ResponseEntity<>(savedMedicine, HttpStatus.CREATED);
//		
//		
//	}
	
//	@GetMapping
//	public ResponseEntity<List<Medicine>> getAllMedicines(){
//		
//		return ResponseEntity.ok(medicineService.getAllMedicines());
//	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Medicine> updateMedicine(@PathVariable Long id, @Valid @RequestBody MedicineDTO dto){
		
		return ResponseEntity.ok(medicineService.updateMedicine(id, dto));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteMedicine(@PathVariable Long id){
		
		medicineService.deleteMedicine(id);
		return ResponseEntity.noContent().build();
		}
	
}
