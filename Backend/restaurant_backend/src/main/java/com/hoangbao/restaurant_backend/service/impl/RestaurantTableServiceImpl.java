package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CreateTableRequestDTO;
import com.hoangbao.restaurant_backend.dto.TableResponseDTO;
import com.hoangbao.restaurant_backend.entity.Area;
import com.hoangbao.restaurant_backend.entity.RestaurantTable;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.enums.TableStatus;
import com.hoangbao.restaurant_backend.repository.AreaRepository;
import com.hoangbao.restaurant_backend.repository.RestaurantTableRepository;
import com.hoangbao.restaurant_backend.service.RestaurantTableService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RestaurantTableServiceImpl implements RestaurantTableService {

    private final RestaurantTableRepository tableRepository;
    private final AreaRepository areaRepository;

    public RestaurantTableServiceImpl(RestaurantTableRepository tableRepository, AreaRepository areaRepository) {
        this.tableRepository = tableRepository;
        this.areaRepository = areaRepository;
    }

    @Override
    @Transactional
    public TableResponseDTO createTable(CreateTableRequestDTO dto) {
        Area area = areaRepository.findById(dto.getAreaId())
                .orElseThrow(() -> new ResourceNotFoundException("Area not found with id: " + dto.getAreaId()));

        RestaurantTable table = new RestaurantTable();
        table.setArea(area);
        table.setTableNumber(dto.getTableNumber());
        table.setCapacity(dto.getCapacity());
        table.setStatus(TableStatus.available); // Mặc định status

        RestaurantTable savedTable = tableRepository.save(table);
        return mapToTableResponseDTO(savedTable);
    }

    @Override
    public List<TableResponseDTO> getAllTables() {
        return tableRepository.findAll().stream()
                .map(this::mapToTableResponseDTO)
                .collect(Collectors.toList());
    }

    private TableResponseDTO mapToTableResponseDTO(RestaurantTable table) {
        TableResponseDTO dto = new TableResponseDTO();
        dto.setTableId(table.getTableId());
        dto.setTableNumber(table.getTableNumber());
        dto.setCapacity(table.getCapacity());
        dto.setStatus(table.getStatus());
        dto.setAreaName(table.getArea().getAreaName());
        return dto;
    }
}