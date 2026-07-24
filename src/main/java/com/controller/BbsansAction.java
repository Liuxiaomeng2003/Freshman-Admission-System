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
public class BbsansAction{
	
	@Autowired
	private BbsansService bbsansService;
	
	//查询所有帖子回复
	@RequestMapping(value="/bbsansList")
	public String bbsansList(Bbsans ser,HttpServletRequest req)throws Exception{
		
		int offset = 0;  //记录偏移量
		int counts = 0;  //总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
			} catch (Exception e) {
		}
		int pageSize = 10;  // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数
		
		counts=bbsansService.getCount(ser);
		List<Bbsans> bbsansList=bbsansService.queryBbsansList(ser, page); //查询所有帖子回复
		
		req.setAttribute("bbsansList", bbsansList);
		
		/** 分页代码开始**/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize;  // 计算总页数
		req.setAttribute("pageItem", pageSize);  // 每页记录数
		req.setAttribute("pageTotal", page_count);  // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1);  // 当前页码
		req.setAttribute("pageUrl", "bbsansList");  // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/bbsans/bbsans_Manage";
	}
	
	//跳转到添加页面
	@RequestMapping(value="/bbsansToAdd")
	public String bbsansToAdd(HttpServletRequest req)throws Exception {
		
		return "/admin/bbsans/bbsans_Add";
	}
		
	//添加帖子回复
	@RequestMapping(value="/bbsansAdd")
	public String bbsansAdd(Bbsans bbsans,HttpServletRequest req)throws Exception{
		bbsansService.insertBbsans(bbsans);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","bbsansToAdd");
		return "common/succeed";
	}

	//删除帖子回复
	@RequestMapping(value="/bbsansDel")
	public String bbsansDel(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		bbsansService.deleteBbsans(id);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","bbsansList");
		return "common/succeed";
	}
	
	//跳转到修改页面
	@RequestMapping(value="/tobbsansEdit")
	public String tobbsansEdit(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Bbsans bbsans=bbsansService.queryBbsansById(id);
		req.setAttribute("bbsans", bbsans);
		
		return "/admin/bbsans/bbsans_Edit";
	}
	
	//跳转到详情页面
	@RequestMapping(value="/tobbsansView")
	public String tobbsansView(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Bbsans bbsans=bbsansService.queryBbsansById(id);
		req.setAttribute("bbsans", bbsans);
		return "/admin/bbsans/bbsans_View";
	}
	
	//修改帖子回复
	@RequestMapping(value="/bbsansEdit")
	public String bbsansEdit(Bbsans bbsans,HttpServletRequest req)throws Exception{
			
		bbsansService.updateBbsans(bbsans);
		
		req.setAttribute("message","操作成功");
		req.setAttribute("path","bbsansList");
		return "common/succeed";
	}
			
}

