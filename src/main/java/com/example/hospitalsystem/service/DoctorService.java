package com.example.hospitalsystem.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.hospitalsystem.entity.Appointment;
import com.example.hospitalsystem.entity.Department;
import com.example.hospitalsystem.entity.Doctor;
import com.example.hospitalsystem.entity.Order;
import com.example.hospitalsystem.mapper.AppointmentMapper;
import com.example.hospitalsystem.mapper.DepartmentMapper;
import com.example.hospitalsystem.mapper.DoctorMapper;
import com.example.hospitalsystem.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorService {
    @Autowired
    private DoctorMapper doctorMapper;
    @Autowired
    private DepartmentMapper departmentMapper;
    @Autowired
    private AppointmentMapper appointmentMapper;
    @Autowired
    private OrderMapper orderMapper;

    /**
     * 医生入职服务
     *
     * @param dCode  医生工号
     * @param dName  医生姓名
     * @param dTitle 医生职称
     * @param dDpmt  部门名称
     * @param dI     医生简介
     * @return 医生实体
     * <p>
     * 调用权限：管理员
     */
    @Transactional
    public Doctor OnboardingService(String dCode, String dName, String dTitle, String dDpmt, String dI) {
        Doctor doctor = new Doctor();
        doctor.setDoctorCode(dCode);
        doctor.setDoctorName(dName);
        doctor.setTitle(dTitle);
        doctor.setIntroduction(dI);
        Department department = departmentMapper.selectOne(new QueryWrapper<Department>().eq("depName", dDpmt));
        doctor.setDepId(department.getId());
        doctorMapper.insert(doctor);
        return doctor;
    }

    /**
     * 医生离职服务
     *
     * @param dId 医生ID
     * @return 是否成功离职
     * <p>
     * 调用权限：管理员
     */
    @Transactional
    public Boolean OffboardingService(Integer dId) {
        if (doctorMapper.selectCount(new QueryWrapper<Doctor>().eq("id", dId)) == 0) {
            return true;
        }
        doctorMapper.deleteById(dId);
        return true;
    }

    /**
     * 管理员分页查询医生列表
     *
     * @param current    当前页码
     * @param size       每页大小
     * @param doctorName 医生姓名
     * @param depName    科室名称
     * @return 医生列表和分页信息
     * <p>
     * 调用权限：管理员
     */
    public Page<Doctor> AdminQuery(Long current, Long size, String doctorName, String depName) {
        Page<Doctor> page = new Page<>(current, size);
        QueryWrapper<Doctor> wrapper = new QueryWrapper<>();
        if (doctorName != null && !doctorName.trim().isEmpty()) {
            wrapper.like("doctor_name", doctorName);
        }
        if (depName != null && !depName.trim().isEmpty()) {
            Department department = departmentMapper.selectOne(
                    new QueryWrapper<Department>().eq("dep_name", depName)
            );
            if (department != null) {
                wrapper.eq("dep_id", department.getId());
            }
        }

        return doctorMapper.selectPage(page, wrapper);
    }


    /**
     * 管理医生信息
     *
     * @param id           医生ID
     * @param title        新的职称
     * @param introduction 新的简介
     * @param dDpmt        新的科室名称
     * @return 更新后的医生实体
     * <p>
     * 调用权限：管理员
     */
    @Transactional
    public Doctor manageDoctor(Long id, String title, String introduction, String dDpmt) {
        Doctor doctor = doctorMapper.selectById(id);
        doctor.setTitle(title);
        doctor.setIntroduction(introduction);
        Department department = departmentMapper.selectOne(new QueryWrapper<Department>().eq("depName", dDpmt));
        doctor.setDepId(department.getId());
        doctorMapper.updateById(doctor);
        return doctor;
    }

    /**
     * 医生查询自己的订单列表（分页）
     *
     * @param current  当前页码
     * @param size     每页大小
     * @param doctorId 医生ID
     * @return 分页结果，包含订单列表和分页信息
     * <p>
     * 调用权限：医生
     */
    public Page<Order> orderQuery(Long current, Long size, Long doctorId) {
        Page<Order> page = new Page<>(current, size);
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("doctor_id", doctorId);
        wrapper.orderByDesc("create_time");
        return orderMapper.selectPage(page, wrapper);
    }

    /**
     * 医生完成订单
     *
     * @param oId 订单ID
     * @return 是否成功完成订单
     * <p>
     * 调用权限：医生
     */
    @Transactional
    public Boolean finishOrder(Long oId) {
        Order order = orderMapper.selectById(oId);
        if (order == null) {
            return false;
        }
        if (appointmentMapper.selectCount(new QueryWrapper<Appointment>().eq("order_id", oId)) > 0) {
            appointmentMapper.delete(new QueryWrapper<Appointment>().eq("order_id", oId));
        }
        orderMapper.deleteById(order.getId());
        return true;
    }

}
