package com.example.initial.service;

import com.example.initial.domain.Category;
import com.example.initial.domain.Hardware;
import com.example.initial.dto.HardwareDTO;
import com.example.initial.repository.SpringDataCategoryRepository;
import com.example.initial.repository.SpringDataJpaHardwareRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor

public class HardwareServiceImpl implements HardwareService {

    private SpringDataCategoryRepository categoryRepository;
    private SpringDataJpaHardwareRepository hardwareRepository;

    @Override
    public List<HardwareDTO> getAllHardware() {
        return hardwareRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public List<HardwareDTO> getHardwareByCode(String hardwareCode) {
        return hardwareRepository.findByCode(hardwareCode).stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public HardwareDTO addHardware(HardwareDTO hardware) {
        return convertToDTO(hardwareRepository.save(convertToEntity(hardware)));
    }

    @Override
    public Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id) {
        Optional<Hardware> hardwareToUpdate = hardwareRepository.findById(id);

        if (hardwareToUpdate.isPresent()) {
            Hardware hardware = hardwareToUpdate.get();
            hardware.setCategory(categoryRepository.findByName(hardwareDTO.getCategoryName()));
            hardware.setPrice(hardwareDTO.getHardwarePrice());
            hardware.setCode(hardwareDTO.getHardwareCode());
            hardware.setName(hardwareDTO.getHardwareName());
            Hardware updatedHardware = hardwareRepository.save(hardware);
            return Optional.of(convertToDTO(updatedHardware));
        }
        return null;
    }

    @Override
    public boolean deleteHardware(Integer id) {
        if (hardwareExists(id)) {
            hardwareRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean hardwareExists(Integer id) {
        return hardwareRepository.findById(id).isPresent();
    }

    private HardwareDTO convertToDTO(Hardware hardware) {
        return new HardwareDTO(hardware.getName(), hardware.getCode(), hardware.getPrice(), hardware.getCategory().getName());
    }

    private Hardware convertToEntity(HardwareDTO hardwareDTO) {
        Hardware hardware = new Hardware();
        hardware.setName(hardwareDTO.getHardwareName());
        hardware.setCode(hardwareDTO.getHardwareCode());
        hardware.setPrice(hardwareDTO.getHardwarePrice());
        Category category = categoryRepository.findByName(hardwareDTO.getCategoryName());
        if (category == null) {
            throw new RuntimeException("category not found");
        }
        hardware.setCategory(category);
        return hardware;
    }
}
