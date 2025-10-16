package com.tnsif.adminservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.adminservice.entity.Admin;
import com.tnsif.adminservice.repository.AdminRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class AdminService {

    @Autowired
    private AdminRepository repo;

    // Get all admins
    public List<Admin> listAll() {
        return repo.findAll();
    }

    // Save new admin
    public Admin save(Admin a) {
        return repo.save(a);
    }

    // Get admin by ID or throw 404
    public Admin get(Integer id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Admin not found: " + id));
    }

    // Delete admin by ID or throw 404 if not present
    public void delete(Integer id) {
        if (!repo.existsById(id)) {
            throw new EntityNotFoundException("Admin not found: " + id);
        }
        repo.deleteById(id);
    }

    // Update existing admin by saving merged entity
    public Admin update(Admin a) {
        if (a.getAdminId() == null || !repo.existsById(a.getAdminId())) {
            throw new EntityNotFoundException("Admin not found: " + a.getAdminId());
        }
        return repo.save(a);
    }
}
