package com.VishalProject.AirBnbProject.AirBnbApp.controller;

import com.VishalProject.AirBnbProject.AirBnbApp.dto.HotelDto;
import com.VishalProject.AirBnbProject.AirBnbApp.dto.HotelInfoDto;
import com.VishalProject.AirBnbProject.AirBnbApp.dto.HotelSearchRequest;
import com.VishalProject.AirBnbProject.AirBnbApp.service.HotelService;
import com.VishalProject.AirBnbProject.AirBnbApp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelDto>> searchHotels(
            @RequestBody HotelSearchRequest hotelSearchRequest) {

        Page<HotelDto> page = inventoryService.searchHotels(hotelSearchRequest);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable Long hotelId){
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));

    }
}
