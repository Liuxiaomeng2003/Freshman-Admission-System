package com.controller;

import com.model.Users;
import com.service.UsersService;
import com.util.PageBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
@Controller
public class UsersAction{
	
	@Autowired
	private UsersService usersService;
	
	//查询所有用户
	@RequestMapping(value="/usersList")
	public String usersList(Users ser,HttpServletRequest req)throws Exception{
		
		int offset = 0;  //记录偏移量
		int counts = 0;  //总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
			} catch (Exception e) {
		}
		int pageSize = 10;  // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数
		
		counts=usersService.getCount(ser);
		List<Users> usersList=usersService.queryUsersList(ser, page); //查询所有用户
		
		req.setAttribute("usersList", usersList);
		
		/** 分页代码开始**/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize;  // 计算总页数
		req.setAttribute("pageItem", pageSize);  // 每页记录数
		req.setAttribute("pageTotal", page_count);  // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1);  // 当前页码
		req.setAttribute("pageUrl", "usersList");  // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/users/users_Manage";
	}
	
	//跳转到添加页面
	@RequestMapping(value="/usersToAdd")
	public String usersToAdd(HttpServletRequest req)throws Exception {
		
		return "/admin/users/users_Add";
	}
		
	//添加用户
	@RequestMapping(value="/usersAdd")
	public String usersAdd(Users users,HttpServletRequest req)throws Exception{
		usersService.insertUsers(users);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","usersToAdd");
		return "common/succeed";
	}

	//删除用户
	@RequestMapping(value="/usersDel")
	public String usersDel(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		usersService.deleteUsers(id);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","usersList");
		return "common/succeed";
	}
	
	//跳转到修改页面
	@RequestMapping(value="/tousersEdit")
	public String tousersEdit(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Users users=usersService.queryUsersById(id);
		req.setAttribute("users", users);
		
		return "/admin/users/users_Edit";
	}
	
	//跳转到详情页面
	@RequestMapping(value="/tousersView")
	public String tousersView(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Users users=usersService.queryUsersById(id);
		req.setAttribute("users", users);
		return "/admin/users/users_View";
	}
	
	//修改用户
	@RequestMapping(value="/usersEdit")
	public String usersEdit(Users users,HttpServletRequest req)throws Exception{
			
		usersService.updateUsers(users);
		
		req.setAttribute("message","操作成功");
		req.setAttribute("path","usersList");
		return "common/succeed";
	}
			
}

