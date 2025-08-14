package com.mvc.fx.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class MeterDto {

    private String meterId;
    private MeterType meterType;
    private Date installationDate;
    private Status_Type status_type;
    private String location;

    public enum MeterType{
        Digital, Analog, Smart
    }

    public enum Status_Type{
        Active,Inactive,Faulty
    }

}
