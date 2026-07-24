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
public class CommentsAction {

	@Autowired
	private CommentsService commentsService;

	// 查询所有留言
	@RequestMapping(value = "/commentsList")
	public String commentsList(Comments ser, HttpServletRequest req) throws Exception {

		int offset = 0; // 记录偏移量
		int counts = 0; // 总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
		} catch (Exception e) {
		}
		int pageSize = 10; // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数

		counts = commentsService.getCount(ser);
		List<Comments> commentsList = commentsService.queryCommentsList(ser, page); // 查询所有留言

		req.setAttribute("commentsList", commentsList);

		/** 分页代码开始 **/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize; // 计算总页数
		req.setAttribute("pageItem", pageSize); // 每页记录数
		req.setAttribute("pageTotal", page_count); // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1); // 当前页码
		req.setAttribute("pageUrl", "commentsList"); // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/comments/comments_Manage";
	}

	// 跳转到添加页面
	@RequestMapping(value = "/commentsToAdd")
	public String commentsToAdd(HttpServletRequest req) throws Exception {

		return "/admin/comments/comments_Add";
	}

	// 添加留言
	@RequestMapping(value = "/commentsAdd")
	public String commentsAdd(Comments comments, HttpServletRequest req) throws Exception {
		commentsService.insertComments(comments);
		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "commentsToAdd");
		return "common/succeed";
	}

	// 删除留言
	@RequestMapping(value = "/commentsDel")
	public String commentsDel(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		commentsService.deleteComments(id);
		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "commentsList");
		return "common/succeed";
	}

	// 跳转到修改页面
	@RequestMapping(value = "/tocommentsEdit")
	public String tocommentsEdit(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		Comments comments = commentsService.queryCommentsById(id);
		req.setAttribute("comments", comments);

		return "/admin/comments/comments_Edit";
	}

	// 跳转到详情页面
	@RequestMapping(value = "/tocommentsView")
	public String tocommentsView(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		Comments comments = commentsService.queryCommentsById(id);
		req.setAttribute("comments", comments);
		return "/admin/comments/comments_View";
	}

	// 修改留言
	@RequestMapping(value = "/commentsEdit")
	public String commentsEdit(Comments comments, HttpServletRequest req) throws Exception {

		// 得到当前时间，格式为yyyy-MM-dd HH:mm:ss
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String now = sdf.format(new Date());

		comments.setCatime(now);

		commentsService.updateComments(comments);

		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "commentsList");
		return "common/succeed";
	}

}
