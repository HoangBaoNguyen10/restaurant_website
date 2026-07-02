package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.AreaRequestDTO;
import com.hoangbao.restaurant_backend.dto.AreaResponseDTO;
import java.util.List;

public interface AreaService {
    AreaResponseDTO createArea(AreaRequestDTO areaRequestDTO);

    List<AreaResponseDTO> getAllAreas();
}