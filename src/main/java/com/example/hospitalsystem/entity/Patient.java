package com.example.hospitalsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("patient")
public class Patient {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String patientName;
    private String idCard;
    private String phone;
    private Integer gender;
    private Date dateOfBirth;

    private String identity;
}