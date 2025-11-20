package com.VishalProject.AirBnbProject.AirBnbApp.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class HotelSearchRequest {

    private String city;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer roomCount;


    private Integer page;
    private Integer size;

}
