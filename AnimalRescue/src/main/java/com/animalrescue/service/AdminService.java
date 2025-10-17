package com.animalrescue.service;

import com.animalrescue.entity.Admin;
import com.animalrescue.entity.LoginInfo;
import com.animalrescue.entity.User;
import com.animalrescue.mapper.AdminMapper;
import com.animalrescue.mapper.LoginInfoMapper;
import com.animalrescue.mapper.UserMapper;
import com.animalrescue.utils.UserFriendlyException;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-02-20
 */
@Service
@RequiredArgsConstructor
public class AdminService{

    final AdminMapper adminMapper;
    final LoginInfoMapper loginInfoMapper;
    final UserMapper userMapper;

    public Admin login(String username, String password) {
        Admin admin = adminMapper.selectOne(new LambdaQueryWrapper<Admin>()
                .eq(Admin::getUsername, username)
                .eq(Admin::getPassword, password));
        UserFriendlyException.throwException(admin == null, "用户名或密码错误!");
        //存放登录信息
        LoginInfo loginInfo = new LoginInfo();
        loginInfo.setLoginTime(new Date());
        loginInfo.setLoginUsername(admin.getUsername());
        loginInfo.setLoginName(admin.getName());
        loginInfo.setPhone(admin.getPhone());
        loginInfo.setRole(2);
        loginInfoMapper.insert(loginInfo);
        return admin;
    }

    public Page<Admin> getAdminList(Integer currentPage, Integer pageSize) {
        Page<Admin> userPage = new Page<>(currentPage, pageSize);
        return adminMapper.selectPage(userPage, null);
    }


    public void updateAdmin(Admin admin) {
        adminMapper.updateById(admin);
    }

    public boolean ruleStr(String str) {
        return str.length() < 4;
    }

    public Page<Admin> addAdmin(Admin admin) {
        //验证用户名密码
        UserFriendlyException.throwException(ruleStr(admin.getUsername()), "用户名长度不能小于4!");
        //设置初始密码
        admin.setPassword("123456");
        Admin e = adminMapper.selectOne(new LambdaQueryWrapper<Admin>().eq(Admin::getUsername, admin.getUsername()));
        UserFriendlyException.throwException(e != null, "此用户名已被注册，请重新输入!");
        adminMapper.insert(admin);
        Page<Admin> userPage = new Page<>(1, 5);
        return adminMapper.selectPage(userPage, null);
    }

    @Transactional(rollbackFor = Exception.class)
    public Page<Admin> deleteAdmin(Integer adminId) {
        adminMapper.deleteById(adminId);
        Page<Admin> userPage = new Page<>(1, 5);
        return adminMapper.selectPage(userPage, null);
    }

    public List<Admin> searchAdmin(String name, String phone) {
        QueryWrapper<Admin> w = new QueryWrapper<>();
        if (StringUtils.isNotBlank(name)) {
            w.like("name", name);
        }
        if (StringUtils.isNotBlank(phone)) {
            w.eq("phone", phone);
        }
        return adminMapper.selectList(w);
    }

    public Page<Admin> resetPassword(Integer adminId) {
        Admin admin = adminMapper.selectById(adminId);
        admin.setPassword("123456");
        adminMapper.updateById(admin);
        Page<Admin> userPage = new Page<>(1, 5);
        return adminMapper.selectPage(userPage, null);
    }

    public void updatePassword(String userType, Integer id, String password) {
        if (userType.equals("admin")) {
            Admin admin = adminMapper.selectById(id);
            admin.setPassword(password);
            adminMapper.updateById(admin);
        }
        if (userType.equals("user")) {
            User user = userMapper.selectById(id);
            user.setPassword(password);
            userMapper.updateById(user);
        }
    }
}
