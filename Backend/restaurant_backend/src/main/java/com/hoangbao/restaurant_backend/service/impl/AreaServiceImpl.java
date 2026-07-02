package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.AreaRequestDTO;
import com.hoangbao.restaurant_backend.dto.AreaResponseDTO;
import com.hoangbao.restaurant_backend.entity.Area;
import com.hoangbao.restaurant_backend.repository.AreaRepository;
import com.hoangbao.restaurant_backend.service.AreaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AreaServiceImpl implements AreaService {

    private final AreaRepository areaRepository;

    public AreaServiceImpl(AreaRepository areaRepository) {
        this.areaRepository = areaRepository;
    }

    @Override
    @Transactional
    public AreaResponseDTO createArea(AreaRequestDTO areaRequestDTO) {
        Area area = new Area();
        area.setAreaName(areaRequestDTO.getAreaName());
        area.setSurchargePercent(areaRequestDTO.getSurchargePercent());
        Area savedArea = areaRepository.save(area);
        return mapToAreaResponseDTO(savedArea);
    }

    @Override
    public List<AreaResponseDTO> getAllAreas() {
        return areaRepository.findAllWithTables().stream()
                .map(this::mapToAreaResponseDTO)
                .collect(Collectors.toList());
    }

    private AreaResponseDTO mapToAreaResponseDTO(Area area) {
        AreaResponseDTO dto = new AreaResponseDTO();
        dto.setAreaId(area.getAreaId());
        dto.setAreaName(area.getAreaName());
        dto.setSurchargePercent(area.getSurchargePercent());
        if (area.getRestaurantTables() != null) {
            dto.setTables(area.getRestaurantTables().stream()
                    .map(table -> {
                        AreaResponseDTO.SimpleTableDTO tableDTO = new AreaResponseDTO.SimpleTableDTO();
                        tableDTO.setTableId(table.getTableId());
                        tableDTO.setTableNumber(table.getTableNumber());
                        tableDTO.setCapacity(table.getCapacity());
                        tableDTO.setStatus(table.getStatus());
                        return tableDTO;
                    })
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}