package com.example.hospitalsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("appointment")
public class Appointment {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String appointmentNo;
    private Long scheduleId;
    private Long patientId;
    private Long orderId;

    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime cancelTime;

    @TableField(exist = false)
    private Schedule schedule;
    @TableField(exist = false)
    private Patient patient;
    @TableField(exist = false)
    private Order order;
}