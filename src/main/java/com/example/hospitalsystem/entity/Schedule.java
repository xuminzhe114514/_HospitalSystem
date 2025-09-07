package com.example.hospitalsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Version;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("_schedule")
public class Schedule {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long doctorId;
    private Long depId;
    private LocalDate workDate;
    private String timeSlot;
    private Integer totalQuota;
    private Integer availableQuota;


    @Version
    private Integer version;

    @TableField(exist = false)
    private Doctor doctor;
    @TableField(exist = false)
    private Department department;
}