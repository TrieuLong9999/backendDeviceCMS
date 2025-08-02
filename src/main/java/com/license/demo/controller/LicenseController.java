package com.license.demo.controller;

import com.license.demo.dto.LicenseDto;
import com.license.demo.service.LicenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/licenses")
@CrossOrigin(origins = "*")
public class LicenseController {

    @Autowired
    private LicenseService licenseService;

    @PostMapping
    public ResponseEntity<LicenseDto> createLicense(@Valid @RequestBody LicenseDto licenseDto) {
        try {
            LicenseDto createdLicense = licenseService.createLicense(licenseDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdLicense);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/")
    public ResponseEntity<LicenseDto> updateLicense(@Valid @RequestBody LicenseDto licenseDto) {
        try {
            LicenseDto updatedLicense = licenseService.updateLicense(licenseDto.getLicenseKey(), licenseDto);
            return ResponseEntity.ok(updatedLicense);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{licenseKey}")
    public ResponseEntity<LicenseDto> getLicenseByKey(@PathVariable String licenseKey) {
        try {
            LicenseDto license = licenseService.getLicenseByKey(licenseKey);
            return ResponseEntity.ok(license);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping("get")
    public ResponseEntity<LicenseDto> getLicenseByKeyPost(@RequestBody LicenseDto request) {
        try {
            LicenseDto license = licenseService.getLicenseByKey(request.getLicenseKey());
            return ResponseEntity.ok(license);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping("delete")
    public ResponseEntity<LicenseDto> deleteByLicense(@RequestBody LicenseDto request) {
        try {
            licenseService.deleteLicense(request.getLicenseKey());
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<LicenseDto>> getAllLicenses() {
        List<LicenseDto> licenses = licenseService.getAllLicenses();
        return ResponseEntity.ok(licenses);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<LicenseDto>> getLicensesByCustomer(@PathVariable String customerId) {
        List<LicenseDto> licenses = licenseService.getLicensesByCustomer(customerId);
        return ResponseEntity.ok(licenses);
    }

    @GetMapping("/active")
    public ResponseEntity<List<LicenseDto>> getActiveLicenses() {
        List<LicenseDto> licenses = licenseService.getActiveLicenses();
        return ResponseEntity.ok(licenses);
    }

    @GetMapping("/type/{licenseType}")
    public ResponseEntity<List<LicenseDto>> getLicensesByType(@PathVariable String licenseType) {
        List<LicenseDto> licenses = licenseService.getLicensesByType(licenseType);
        return ResponseEntity.ok(licenses);
    }

//    @PostMapping("delete")
//    public ResponseEntity<Void> deleteLicense(@PathVariable LicenseDto licenseKey) {
//        try {
//            licenseService.deleteLicense(licenseKey.getLicenseKey());
//            return ResponseEntity.noContent().build();
//        } catch (Exception e) {
//            return ResponseEntity.notFound().build();
//        }
//    }

    @PutMapping("/{licenseKey}/activate")
    public ResponseEntity<Void> activateLicense(@PathVariable String licenseKey) {
        try {
            licenseService.activateLicense(licenseKey);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{licenseKey}/deactivate")
    public ResponseEntity<Void> deactivateLicense(@PathVariable String licenseKey) {
        try {
            licenseService.deactivateLicense(licenseKey);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{licenseKey}/exists")
    public ResponseEntity<Boolean> licenseExists(@PathVariable String licenseKey) {
        boolean exists = licenseService.licenseExists(licenseKey);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/count/active")
    public ResponseEntity<Long> getActiveLicenseCount() {
        long count = licenseService.getActiveLicenseCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/inactive")
    public ResponseEntity<Long> getInactiveLicenseCount() {
        long count = licenseService.getInactiveLicenseCount();
        return ResponseEntity.ok(count);
    }

    @PostMapping("/update-expired")
    public ResponseEntity<Integer> updateExpiredLicenses() {
        int updatedCount = licenseService.updateExpiredLicenses();
        return ResponseEntity.ok(updatedCount);
    }
}