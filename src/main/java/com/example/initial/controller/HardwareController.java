package com.example.initial.controller;

import com.example.initial.dto.HardwareDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.initial.service.HardwareService;

import java.util.List;

@RestController
@RequestMapping("/hardware")
@AllArgsConstructor

public class HardwareController {
    private HardwareService hardwareService;

    @GetMapping
    public ResponseEntity<List<HardwareDTO>> getAllHardware() {
        return ResponseEntity.ok(hardwareService.getAllHardware().stream().toList());
    }

    @GetMapping("/{hardwareCode}")
    public ResponseEntity<List<HardwareDTO>> getHardwareByCode(@PathVariable String hardwareCode) {
        return ResponseEntity.ok(hardwareService.getHardwareByCode(hardwareCode).stream().toList());
    }

    @PostMapping("/new")
    public ResponseEntity<?> saveHardware(@Valid @RequestBody HardwareDTO hardwareDTO) {
        HardwareDTO savedHardwareDTO = hardwareService.addHardware(hardwareDTO);
        return ResponseEntity.ok(savedHardwareDTO);
    }

    @PutMapping("/{hardwareId}")
    public ResponseEntity<HardwareDTO> updateHardware(@PathVariable Integer hardwareId, @Valid @RequestBody HardwareDTO hardwareDTO) {
        if (hardwareService.hardwareExists(hardwareId)) {
            hardwareService.updateHardware(hardwareDTO, hardwareId);
            return ResponseEntity.ok(hardwareDTO);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{hardwareId}")
    public ResponseEntity<?> deleteHardware(@PathVariable Integer hardwareId) {
        if (hardwareService.hardwareExists(hardwareId)) {
            boolean isDeleted = hardwareService.deleteHardware(hardwareId);
            if (isDeleted) {
                return new ResponseEntity<>(HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
