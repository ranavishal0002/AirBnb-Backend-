package com.VishalProject.AirBnbProject.AirBnbApp.dto;


import com.VishalProject.AirBnbProject.AirBnbApp.entity.Room;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor

public class HotelInfoDto {
    private HotelDto hotel;
    private List<RoomDto> rooms;
}
