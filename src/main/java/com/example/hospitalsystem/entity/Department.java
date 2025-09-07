package com.example.hospitalsystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("department")
public class Department {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String depCode;
    private String depName;
    private String description;
    private Integer status;
}
