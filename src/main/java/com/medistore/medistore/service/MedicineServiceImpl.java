package com.medistore.medistore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medistore.medistore.dto.MedicineDTO;
import com.medistore.medistore.entity.Medicine;
import com.medistore.medistore.exception.ResourceNotFoundException;
import com.medistore.medistore.repository.MedicineRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional



public class MedicineServiceImpl implements MedicineService{
	
	@Autowired
	private MedicineRepository medicineRepository;


	@Override
	public Medicine addMedicine(MedicineDTO dto) {
		Medicine medicine = new Medicine();
		
		medicine.setName(dto.getName());
		medicine.setBatchNo(dto.getBatchNo());
		medicine.setExpiryDate(dto.getExpiryDate());
		medicine.setPrice(dto.getPrice());
		medicine.setQuantity(dto.getQuantity());
		
		return medicineRepository.save(medicine);
	}
	
	@Override
	public List<Medicine> getAllMedicines() {
		// TODO Auto-generated method stub
		return medicineRepository.findAll();
	}

	@Override
	public Medicine updateMedicine(Long id, MedicineDTO dto) {
		Medicine medicine = medicineRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Message not found with id" + id));
		
		medicine.setName(dto.getName());
		medicine.setBatchNo(dto.getBatchNo());
		medicine.setExpiryDate(dto.getExpiryDate());
		medicine.setPrice(dto.getPrice());
		medicine.setQuantity(dto.getQuantity());
		return medicineRepository.save(medicine);
	}

	@Override
	public void deleteMedicine(Long id) {
		Medicine medicine = medicineRepository.findById(id).orElseThrow(()-> new RuntimeException("Message not found with id" + id));
		
		 medicineRepository.delete(medicine);
		
	}
	

}
