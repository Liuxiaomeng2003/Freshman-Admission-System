package com.controller;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.*;
import com.service.*;

import com.util.*;

@Controller
public class AdminAction {

	@Autowired
	private AdminService adminService;

	// 查询所有管理员
	@RequestMapping(value = "/adminList")
	public String adminList(Admin ser, HttpServletRequest req) throws Exception {

		int offset = 0; // 记录偏移量
		int counts = 0; // 总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
		} catch (Exception e) {
		}
		int pageSize = 10; // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数

		ser.setArole("管理员");

		counts = adminService.getCount(ser);
		List<Admin> adminList = adminService.queryAdminList(ser, page); // 查询所有管理员

		req.setAttribute("adminList", adminList);

		/** 分页代码开始 **/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize; // 计算总页数
		req.setAttribute("pageItem", pageSize); // 每页记录数
		req.setAttribute("pageTotal", page_count); // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1); // 当前页码
		req.setAttribute("pageUrl", "adminList"); // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/admin/admin_Manage";
	}

	// 跳转到添加页面
	@RequestMapping(value = "/adminToAdd")
	public String adminToAdd(HttpServletRequest req) throws Exception {

		return "/admin/admin/admin_Add";
	}

	// 添加管理员
	@RequestMapping(value = "/adminAdd")
	public String adminAdd(Admin admin, HttpServletRequest req) throws Exception {
		Admin ad = new Admin();
		ad.setLname(admin.getLname());

		List<Admin> list = adminService.queryAdminList(ad, null);

		if (list != null && list.size() > 0) {
			req.setAttribute("alert", "该账号已存在，请重新输入");
		} else {
			admin.setArole("管理员");
			adminService.insertAdmin(admin);
			req.setAttribute("message", "操作成功");
			req.setAttribute("path", "adminToAdd");
		}
		return "common/succeed";
	}

	// 删除管理员
	@RequestMapping(value = "/adminDel")
	public String adminDel(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		adminService.deleteAdmin(id);
		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "adminList");
		return "common/succeed";
	}

	// 跳转到修改页面
	@RequestMapping(value = "/toadminEdit")
	public String toadminEdit(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		Admin admin = adminService.queryAdminById(id);
		req.setAttribute("admin", admin);

		return "/admin/admin/admin_Edit";
	}

	// 跳转到详情页面
	@RequestMapping(value = "/toadminView")
	public String toadminView(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		Admin admin = adminService.queryAdminById(id);
		req.setAttribute("admin", admin);
		return "/admin/admin/admin_View";
	}

	// 修改管理员
	@RequestMapping(value = "/adminEdit")
	public String adminEdit(Admin admin, HttpServletRequest req) throws Exception {

		adminService.updateAdmin(admin);

		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "adminList");
		return "common/succeed";
	}

	// 登录
	@RequestMapping(value = "/adminLogin", produces = "text/html;charset=UTF-8")
	public String adminLogin(HttpServletRequest req) throws Exception {

		req.setCharacterEncoding("UTF-8");

		Admin admin = new Admin();
		admin.setLname(req.getParameter("txtUserName"));
		admin.setLoginpassword(req.getParameter("txtPassWord"));

		List<Admin> adminList = adminService.queryAdminList(admin, null);
		if (adminList != null && adminList.size() > 0) {
			Admin admin2 = (Admin) adminList.get(0);
			HttpSession session = req.getSession();
			session.setAttribute("adminId", admin2.getAid());
			session.setAttribute("adminLname", admin2.getLname());
			session.setAttribute("role", admin2.getArole());
			req.setAttribute("message", "登录成功");
			req.setAttribute("path", "adminindex"); // 跳转到后台首页
		} else {
			req.setAttribute("alert", "用户名或密码错误");
			req.setAttribute("path", "/");
		}

		return "common/succeed";
	}

	// 修改密码
	@RequestMapping(value = "/adminPass")
	public String adminPass(HttpServletRequest req) throws Exception {
		HttpSession session = req.getSession();

		String pwd1 = req.getParameter("txt_pwd");
		String pwd2 = req.getParameter("txt_pwd2");
		String pwd3 = req.getParameter("txt_pwd3");

		if (!pwd2.equals(pwd3)) {
			req.setAttribute("alert", "新密码和确认密码不一致，请重新输入");
		} else {

			String role = (String) session.getAttribute("role");// 用户角色
			if (role.equals("管理员") || role.equals("超级管理员")) {
				Integer Aid = (Integer) session.getAttribute("adminId");// 用户ID

				Admin admin = new Admin();
				admin.setAid(Aid);
				admin.setLoginpassword(pwd1);

				int temp = adminService.getCount(admin); // 查询数据库中是否存在该用户
				if (temp > 0) {
					admin.setLoginpassword(pwd2); // 设置新密码

					adminService.updateAdmin(admin); // 更新密码

					req.setAttribute("message", "修改成功");
					req.setAttribute("path", "/toadminpass");

				} else {
					req.setAttribute("alert", "原密码错误，请重新输入");

				}
			}

		}
		return "common/succeed";
	}

}
