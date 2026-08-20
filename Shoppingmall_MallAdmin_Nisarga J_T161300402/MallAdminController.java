package com.tnsif.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.Entity.MallAdmin;
import com.tnsif.Service.MallAdminService;

@RestController
@RequestMapping("/malladmins")
public class MallAdminController {

    @Autowired 
    private MallAdminService mallAdminService;

    // Create Mall Admin
    @PostMapping
    public MallAdmin saveMallAdmin(@RequestBody MallAdmin mallAdmin) {
        return mallAdminService.saveMallAdmin(mallAdmin);
    }

    // Get all Mall Admins
    @GetMapping
    public List<MallAdmin> getAllMallAdmins() {
        return mallAdminService.getAllMallAdmins();
    }

    // Get Mall Admin by ID
    @GetMapping("/{id}")
    public MallAdmin getMallAdminById(@PathVariable int id) {
        return mallAdminService.getMallAdminById(id);
    }

    // Update Mall Admin
    @PutMapping("/{id}")
    public MallAdmin updateMallAdmin(@PathVariable int id,
                                     @RequestBody MallAdmin mallAdmin) {

        mallAdmin.setAdminId(id);

        return mallAdminService.saveMallAdmin(mallAdmin);
    }

    // Delete Mall Admin
    @DeleteMapping("/{id}")
    public String deleteMallAdmin(@PathVariable int id) {
        mallAdminService.deleteMallAdmin(id);
        return "Mall Admin deleted successfully";
    }
}