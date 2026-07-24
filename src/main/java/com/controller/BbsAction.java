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
public class BbsAction{
	
	@Autowired
	private BbsService bbsService;
	
	//查询所有帖子
	@RequestMapping(value="/bbsList")
	public String bbsList(Bbs ser,HttpServletRequest req)throws Exception{
		
		int offset = 0;  //记录偏移量
		int counts = 0;  //总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
			} catch (Exception e) {
		}
		int pageSize = 10;  // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数
		
		counts=bbsService.getCount(ser);
		List<Bbs> bbsList=bbsService.queryBbsList(ser, page); //查询所有帖子
		
		req.setAttribute("bbsList", bbsList);
		
		/** 分页代码开始**/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize;  // 计算总页数
		req.setAttribute("pageItem", pageSize);  // 每页记录数
		req.setAttribute("pageTotal", page_count);  // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1);  // 当前页码
		req.setAttribute("pageUrl", "bbsList");  // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/bbs/bbs_Manage";
	}
	
	//跳转到添加页面
	@RequestMapping(value="/bbsToAdd")
	public String bbsToAdd(HttpServletRequest req)throws Exception {
		
		return "/admin/bbs/bbs_Add";
	}
		
	//添加帖子
	@RequestMapping(value="/bbsAdd")
	public String bbsAdd(Bbs bbs,HttpServletRequest req)throws Exception{
		bbsService.insertBbs(bbs);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","bbsToAdd");
		return "common/succeed";
	}

	//删除帖子
	@RequestMapping(value="/bbsDel")
	public String bbsDel(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		bbsService.deleteBbs(id);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","bbsList");
		return "common/succeed";
	}
	
	//跳转到修改页面
	@RequestMapping(value="/tobbsEdit")
	public String tobbsEdit(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Bbs bbs=bbsService.queryBbsById(id);
		req.setAttribute("bbs", bbs);
		
		return "/admin/bbs/bbs_Edit";
	}
	
	//跳转到详情页面
	@RequestMapping(value="/tobbsView")
	public String tobbsView(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Bbs bbs=bbsService.queryBbsById(id);
		req.setAttribute("bbs", bbs);
		return "/admin/bbs/bbs_View";
	}
	
	//修改帖子
	@RequestMapping(value="/bbsEdit")
	public String bbsEdit(Bbs bbs,HttpServletRequest req)throws Exception{
			
		bbsService.updateBbs(bbs);
		
		req.setAttribute("message","操作成功");
		req.setAttribute("path","bbsList");
		return "common/succeed";
	}
			
}

