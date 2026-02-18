package com.hrms.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@Entity
@Table(name = "holidays")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Holiday {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "holiday_date")
    private LocalDate holidayDate;

    private String day;
    private String type;

    public Long getId() { return id; }
    public String getName() { return name; }
    public LocalDate getHolidayDate() { return holidayDate; }
    public String getDay() { return day; }
    public String getType() { return type; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setHolidayDate(LocalDate holidayDate) { this.holidayDate = holidayDate; }
    public void setDay(String day) { this.day = day; }
    public void setType(String type) { this.type = type; }
}
