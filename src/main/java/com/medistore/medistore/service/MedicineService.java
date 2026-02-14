package com.medistore.medistore.service;

import java.util.List;

import com.medistore.medistore.dto.MedicineDTO;
import com.medistore.medistore.entity.Medicine;

public interface MedicineService {

    Medicine addMedicine(MedicineDTO medicineDTO);

    List<Medicine> getAllMedicines();
    
    Medicine updateMedicine(Long id, MedicineDTO dto);
    
    void deleteMedicine(Long id);
}
