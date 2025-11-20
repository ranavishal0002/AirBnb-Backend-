package com.VishalProject.AirBnbProject.AirBnbApp.service;

import com.VishalProject.AirBnbProject.AirBnbApp.dto.HotelDto;
import com.VishalProject.AirBnbProject.AirBnbApp.dto.HotelSearchRequest;
import com.VishalProject.AirBnbProject.AirBnbApp.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories( Room room);

    Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
