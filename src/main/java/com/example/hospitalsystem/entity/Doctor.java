package com.example.hospitalsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("doctor")
public class Doctor {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String doctorCode;
    private String doctorName;
    private String title;
    private String introduction;

    private Long depId;


    @TableField(exist = false)
    private Department department;
}