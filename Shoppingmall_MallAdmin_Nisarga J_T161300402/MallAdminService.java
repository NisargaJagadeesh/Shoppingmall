package com.tnsif.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Entity.MallAdmin;
import com.tnsif.Repository.MallAdminRepository;

@Service
public class MallAdminService {

    @Autowired
    private MallAdminRepository mallAdminRepository;

    // Create or Update Mall Admin
    public MallAdmin saveMallAdmin(MallAdmin mallAdmin) {
        return mallAdminRepository.save(mallAdmin);
    }

    // Get all Mall Admins
    public List<MallAdmin> getAllMallAdmins() {
        return mallAdminRepository.findAll();
    }

    // Get Mall Admin by ID
    public MallAdmin getMallAdminById(int id) {
        return mallAdminRepository.findById(id).orElse(null);
    }

    // Delete Mall Admin
    public void deleteMallAdmin(int id) {
        mallAdminRepository.deleteById(id);
    }
}