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
public class NoticeAction {

	@Autowired
	private NoticeService noticeService;

	// 查询所有通知
	@RequestMapping(value = "/noticeList")
	public String noticeList(Notice ser, HttpServletRequest req) throws Exception {

		int offset = 0; // 记录偏移量
		int counts = 0; // 总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
		} catch (Exception e) {
		}
		int pageSize = 10; // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数

		counts = noticeService.getCount(ser);
		List<Notice> noticeList = noticeService.queryNoticeList(ser, page); // 查询所有通知

		// 遍历
		for (Notice notice2 : noticeList) {
			notice2.setNmemo(removeHTML.Html2Text(notice2.getNmemo()));

		}

		req.setAttribute("noticeList", noticeList);

		/** 分页代码开始 **/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize; // 计算总页数
		req.setAttribute("pageItem", pageSize); // 每页记录数
		req.setAttribute("pageTotal", page_count); // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1); // 当前页码
		req.setAttribute("pageUrl", "noticeList"); // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/notice/notice_Manage";
	}

	// 跳转到添加页面
	@RequestMapping(value = "/noticeToAdd")
	public String noticeToAdd(HttpServletRequest req) throws Exception {

		return "/admin/notice/notice_Add";
	}

	// 添加通知
	@RequestMapping(value = "/noticeAdd")
	public String noticeAdd(Notice notice, HttpServletRequest req) throws Exception {
		noticeService.insertNotice(notice);
		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "noticeToAdd");
		return "common/succeed";
	}

	// 删除通知
	@RequestMapping(value = "/noticeDel")
	public String noticeDel(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		noticeService.deleteNotice(id);
		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "noticeList");
		return "common/succeed";
	}

	// 跳转到修改页面
	@RequestMapping(value = "/tonoticeEdit")
	public String tonoticeEdit(HttpServletRequest req) throws Exception {
		int id = 4;
		Notice notice = noticeService.queryNoticeById(id);
		req.setAttribute("notice", notice);

		return "/admin/notice/notice_Edit";
	}

	// 跳转到详情页面
	@RequestMapping(value = "/tonoticeView")
	public String tonoticeView(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		Notice notice = noticeService.queryNoticeById(id);
		req.setAttribute("notice", notice);
		return "/admin/notice/notice_View";
	}

	// 修改通知
	@RequestMapping(value = "/noticeEdit")
	public String noticeEdit(Notice notice, HttpServletRequest req) throws Exception {

		noticeService.updateNotice(notice);

		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "tonoticeEdit");
		return "common/succeed";
	}

}
