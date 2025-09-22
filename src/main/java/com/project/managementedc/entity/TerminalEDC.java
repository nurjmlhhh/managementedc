package com.project.managementedc.entity;

import java.time.LocalDateTime;

import javax.persistence.*;

import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TerminalEDC {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String terminalId;
    private String location;
    private String status;
    private String merchantId;
    private String model;
    private String serialNumber;
    private String firmwareVersion;
    private String connectionType;
    private String ipAddress;
    private LocalDateTime installedDate;
    private LocalDateTime lastUpdate;
   
}
