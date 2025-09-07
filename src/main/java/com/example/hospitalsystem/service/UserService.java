package com.example.hospitalsystem.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.hospitalsystem.entity.User;
import com.example.hospitalsystem.exception.MultipleUserException;
import com.example.hospitalsystem.exception.NoUserException;
import com.example.hospitalsystem.exception.PasswordException;
import com.example.hospitalsystem.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private EncryptionService encryptionService;

    /**
     * 用户登录服务
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录成功的用户实体
     * @throws NoUserException   无用户异常
     * @throws PasswordException 密码错误异常
     *                           <p>
     *                           调用权限：所有用户
     */
    public User LoginService(String username, String password) {
        BCryptPasswordEncoder passwordEncoder = encryptionService.encryptionService();
        Wrapper<User> wrapper = Wrappers.<User>query().eq("username", username);
        User user = userMapper.selectOne(wrapper);
        if (user == null) throw new NoUserException(null);
        if (!encryptionService.encryptionService().matches(password, user.getPassword()))
            throw new PasswordException(null);
        return user;
    }

    /**
     * 用户注册服务
     *
     * @param username 用户名
     * @param password 密码
     * @param name     用户真实姓名
     * @param depId    所属部门ID
     * @return 注册成功的用户实体
     * @throws MultipleUserException 复数用户异常
     *                               <p>
     *                               调用权限：所有用户
     */
    @Transactional
    public User SignUpService(String username, String password, String name, Long depId) {
        BCryptPasswordEncoder passwordEncoder = encryptionService.encryptionService();
        User user = new User();
        user.setUsername(username);
        password = passwordEncoder.encode(password);
        if (userMapper.selectCount(new QueryWrapper<User>().eq("username", username)) > 0)
            throw new MultipleUserException(null);
        user.setPassword(password);
        user.setName(name);
        user.setDepId(depId);
        user.setRole(2);
        user.setStatus(1);
        userMapper.insert(user);
        return user;
    }

    /**
     * 用户账户注销服务
     *
     * @param username 用户名
     * @param password 密码
     * @return 是否成功注销
     * @throws NoUserException   无用户异常
     * @throws PasswordException 密码错误异常
     *                           <p>
     *                           调用权限：用户本人或管理员
     */
    @Transactional
    public Boolean PurgeService(String username, String password) {
        User user = userMapper.selectOne(Wrappers.<User>query().eq("username", username));
        if (user == null) throw new NoUserException(null);
        if (!encryptionService.encryptionService().matches(password, user.getPassword()))
            throw new PasswordException(null);
        userMapper.deleteById(user.getId());
        return true;
    }

    /**
     * 管理员管理用户信息
     *
     * @param Id      用户ID
     * @param depId   新的部门ID
     * @param status  新的状态
     * @param role    新的角色
     * @param newname 新的姓名
     * @return 更新后的用户实体
     * <p>
     * 调用权限：管理员
     */
    @Transactional
    public User manageUser(Long Id, Long depId, Integer status, Integer role, String newname) {
        User user = userMapper.selectById(Id);
        user.setRole(role);
        user.setDepId(depId);
        user.setStatus(status);
        user.setName(newname);
        userMapper.updateById(user);
        user = userMapper.selectById(Id);
        return user;
    }

    /**
     * 管理员分页查询用户列表
     *
     * @param current  当前页码
     * @param size     每页大小
     * @param username 用户名
     * @param role     角色
     * @return 分页结果，包含用户列表和分页信息
     * <p>
     * 调用权限：管理员
     */
    public Page<User> AdminQueryByPage(Long current, Long size, String username, Integer role) {
        Page<User> page = new Page<>(current, size);
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(username), "username", username)
                .eq(role != null, "role", role);
        return userMapper.selectPage(page, wrapper);
    }

    /**
     * 切换用户状态
     *
     * @param Id 用户ID
     * @return 操作是否成功
     * <p>
     * 调用权限：管理员
     */
    @Transactional
    public Boolean toggleUserStatus(Long Id) {
        User user = userMapper.selectById(Id);
        user.setStatus(user.getStatus() == 1 ? 0 : 1);
        userMapper.updateById(user);
        return true;
    }

    /**
     * 重置用户密码
     *
     * @param Id          用户ID
     * @param newpassword 新密码
     * @return 操作是否成功（如果新密码与旧密码相同，返回false）
     * <p>
     * 调用权限：管理员
     */
    @Transactional
    public Boolean resetPassword(Long Id, String newpassword) {
        User user = userMapper.selectById(Id);
        if (encryptionService.encryptionService().matches(newpassword, user.getPassword())) {
            return false;
        }
        newpassword = encryptionService.encryptionService().encode(newpassword);
        user.setPassword(newpassword);
        userMapper.updateById(user);
        return true;
    }

}
