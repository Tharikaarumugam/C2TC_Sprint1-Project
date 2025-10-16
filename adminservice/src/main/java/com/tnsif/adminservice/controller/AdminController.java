package com.tnsif.adminservice.controller;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.tnsif.adminservice.entity.Admin;
import com.tnsif.adminservice.service.AdminService;
import com.tnsif.adminservice.dto.AdminRequest;
import com.tnsif.adminservice.dto.AdminResponse;

import jakarta.validation.Valid;

@RestController
@Validated
public class AdminController {

    @Autowired
    private AdminService service;

    private static AdminResponse toResponse(Admin a) {
        return new AdminResponse(a.getAdminId(), a.getAdminName(), a.getEmail());
    }

    @GetMapping({"/admins", "/adminservice"})
    public List<AdminResponse> list() {
        return service.listAll().stream().map(AdminController::toResponse).collect(Collectors.toList());
    }

    @PostMapping({"/admins", "/adminservice"})
    public ResponseEntity<AdminResponse> add(@Valid @RequestBody AdminRequest req) {
        Admin a = new Admin();
        a.setAdminName(req.getAdminName());
        a.setEmail(req.getEmail());
        a.setPassword(req.getPassword());
        Admin saved = service.save(a);
        URI location = URI.create("/admins/" + saved.getAdminId());
        return ResponseEntity.created(location).body(toResponse(saved));
    }

    @GetMapping({"/admins/{id}", "/adminservice/{id}"})
    public ResponseEntity<AdminResponse> get(@PathVariable Integer id) {
        Admin a = service.get(id);
        return ResponseEntity.ok(toResponse(a));
    }

    @DeleteMapping({"/admins/{id}", "/adminservice/{id}"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PutMapping({"/admins/{id}", "/adminservice/{id}"})
    public ResponseEntity<AdminResponse> update(@PathVariable Integer id, @Valid @RequestBody AdminRequest req) {
        Admin exist = service.get(id);
        exist.setAdminName(req.getAdminName());
        exist.setEmail(req.getEmail());
        exist.setPassword(req.getPassword());
        Admin updated = service.update(exist);
        return ResponseEntity.ok(toResponse(updated));
    }
}
