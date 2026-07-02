package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CreateTableRequestDTO;
import com.hoangbao.restaurant_backend.dto.TableResponseDTO;
import java.util.List;

public interface RestaurantTableService {
    TableResponseDTO createTable(CreateTableRequestDTO createTableRequestDTO);

    List<TableResponseDTO> getAllTables();
}