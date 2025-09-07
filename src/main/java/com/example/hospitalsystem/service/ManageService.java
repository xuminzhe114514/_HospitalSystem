package com.example.hospitalsystem.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.hospitalsystem.entity.Appointment;
import com.example.hospitalsystem.entity.Department;
import com.example.hospitalsystem.entity.Order;
import com.example.hospitalsystem.entity.Schedule;
import com.example.hospitalsystem.mapper.AppointmentMapper;
import com.example.hospitalsystem.mapper.DepartmentMapper;
import com.example.hospitalsystem.mapper.OrderMapper;
import com.example.hospitalsystem.mapper.ScheduleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class ManageService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private AppointmentMapper appointmentMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private DepartmentMapper departmentMapper;

    @Transactional
    public Appointment acceptAppointment(Long scheduleId, Long patientId, Integer status, LocalDateTime createTime) {
        Appointment appointment = new Appointment();
        appointment.setScheduleId(scheduleId);
        appointment.setPatientId(patientId);
        appointment.setStatus(status);
        appointment.setCreateTime(createTime);
        appointmentMapper.insert(appointment);
    }

    @Transactional
    public Order toOrder(Long appointmentId, BigDecimal amount, Integer paymentMethod, LocalDateTime payTime) {
        Appointment appointment = appointmentMapper.selectById(appointmentId);
        Order order = new Order();
        order.setAppointmentId(appointmentId);
    }

    @Transactional
    public boolean updateAppointment() {
    }

    @Transactional
    public boolean updateOrder() {
    }

    @Transactional
    public boolean cancelAppointment() {
    }

    @Transactional
    public boolean cancelOrder() {
    }

    @Transactional
    public boolean addDepartment(String depCode, String depName, String description) {
        Department department = new Department();
        department.setDepCode(depCode);
        department.setDepName(depName);
        department.setDescription(description);
        department.setStatus(1);
        departmentMapper.insert(department);
        return true;
    }

    @Transactional
    public boolean manageDepartment(String depCode, String description, Integer status) {
        Department department = departmentMapper.selectOne(new QueryWrapper<Department>().eq("depCode", depCode));
        department.setDescription(description);
        department.setStatus(status);
        departmentMapper.updateById(department);
        return true;
    }

    public Page<Department> AdminQueryDep(Long current, Long size, Integer status) {
        Page<Department> page = new Page<>(current, size);
        QueryWrapper<Department> wrapper = new QueryWrapper<>();
        return departmentMapper.selectPage(page, wrapper.eq("status", status));
    }

    @Transactional
    public boolean addScheduleItem(Schedule schedule) {
        scheduleMapper.insert(schedule);
        return true;
    }

    @Transactional
    public boolean deleteScheduleItem(Schedule schedule) {

    }

    public Page<Schedule> AdminQuerySch(Long current, Long size) {

    }


}
