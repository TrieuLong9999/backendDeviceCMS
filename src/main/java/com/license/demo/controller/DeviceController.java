package com.license.demo.controller;

import com.license.demo.dto.DeviceDto;
import com.license.demo.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/devices")
@CrossOrigin(origins = "*")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @PostMapping
    public ResponseEntity<DeviceDto> addDevice(@Valid @RequestBody DeviceDto deviceDto) {
        try {
            DeviceDto addedDevice = deviceService.addDevice(deviceDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(addedDevice);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{deviceId}")
    public ResponseEntity<DeviceDto> updateDevice(@PathVariable Long deviceId,
                                                  @Valid @RequestBody DeviceDto deviceDto) {
        try {
            DeviceDto updatedDevice = deviceService.updateDevice(deviceId, deviceDto);
            return ResponseEntity.ok(updatedDevice);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{deviceId}")
    public ResponseEntity<DeviceDto> getDeviceById(@PathVariable Long deviceId) {
        try {
            DeviceDto device = deviceService.getDeviceById(deviceId);
            return ResponseEntity.ok(device);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/license")
    public ResponseEntity<List<DeviceDto>> getDevicesByLicense(@RequestBody DeviceDto deviceDto) {
        List<DeviceDto> devices = deviceService.getDevicesByLicense(deviceDto.getLicenseKey());
        return ResponseEntity.ok(devices);
    }

    @GetMapping("/license/{licenseKey}/active")
    public ResponseEntity<List<DeviceDto>> getActiveDevicesByLicense(@PathVariable String licenseKey) {
        List<DeviceDto> devices = deviceService.getActiveDevicesByLicense(licenseKey);
        return ResponseEntity.ok(devices);
    }

    @GetMapping
    public ResponseEntity<List<DeviceDto>> getAllDevices() {
        List<DeviceDto> devices = deviceService.getAllDevices();
        return ResponseEntity.ok(devices);
    }

    @GetMapping("/active")
    public ResponseEntity<List<DeviceDto>> getActiveDevices() {
        List<DeviceDto> devices = deviceService.getActiveDevices();
        return ResponseEntity.ok(devices);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<DeviceDto>> getDevicesByCustomer(@PathVariable String customerId) {
        List<DeviceDto> devices = deviceService.getDevicesByCustomer(customerId);
        return ResponseEntity.ok(devices);
    }

    @GetMapping("/search")
    public ResponseEntity<List<DeviceDto>> searchDevices(@RequestParam String term) {
        List<DeviceDto> devices = deviceService.searchDevices(term);
        return ResponseEntity.ok(devices);
    }

    @DeleteMapping("/{deviceId}")
    public ResponseEntity<Void> removeDevice(@PathVariable Long deviceId) {
        try {
            deviceService.removeDevice(deviceId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/license/{licenseKey}/name/{deviceName}")
    public ResponseEntity<Void> removeDeviceByLicenseAndName(@PathVariable String licenseKey,
                                                             @PathVariable String deviceName) {
        try {
            deviceService.removeDeviceByLicenseAndName(licenseKey, deviceName);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/license/{licenseKey}/all")
    public ResponseEntity<Void> removeAllDevicesByLicense(@PathVariable String licenseKey) {
        try {
            deviceService.removeAllDevicesByLicense(licenseKey);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{deviceId}/deactivate")
    public ResponseEntity<Void> deactivateDevice(@PathVariable Long deviceId) {
        try {
            deviceService.deactivateDevice(deviceId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{deviceId}/activity")
    public ResponseEntity<Void> updateDeviceActivity(@PathVariable Long deviceId) {
        try {
            deviceService.updateDeviceActivity(deviceId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/license/count")
    public ResponseEntity<Long> getDeviceCountByLicense(@RequestBody DeviceDto licenseKey) {
        long count = deviceService.getDeviceCountByLicense(licenseKey.getLicenseKey());
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/active")
    public ResponseEntity<Long> getActiveDeviceCount() {
        long count = deviceService.getActiveDeviceCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/license/{licenseKey}/name/{deviceName}/exists")
    public ResponseEntity<Boolean> deviceExists(@PathVariable String licenseKey,
                                                @PathVariable String deviceName) {
        boolean exists = deviceService.deviceExists(licenseKey, deviceName);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/inactive")
    public ResponseEntity<List<DeviceDto>> getInactiveDevices(@RequestParam String threshold) {
        try {
            LocalDateTime thresholdDateTime = LocalDateTime.parse(threshold);
            List<DeviceDto> devices = deviceService.getInactiveDevices(thresholdDateTime);
            return ResponseEntity.ok(devices);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
