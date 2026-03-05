package com.example.initial.service;

import com.example.initial.dto.HardwareDTO;

import java.util.List;
import java.util.Optional;

public interface HardwareService {
    List<HardwareDTO> getAllHardware();
    List<HardwareDTO> getHardwareByCode(String hardwareCode);
    HardwareDTO addHardware(HardwareDTO hardware);
    Optional<HardwareDTO> updateHardware(HardwareDTO hardware, Integer id);
    boolean deleteHardware(Integer id);
    boolean hardwareExists(Integer id);
}
