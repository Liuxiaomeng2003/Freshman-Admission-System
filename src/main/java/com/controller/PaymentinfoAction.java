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
public class PaymentinfoAction {

	@Autowired
	private PaymentinfoService paymentinfoService;

	// 查询所有缴费信息
	@RequestMapping(value = "/paymentinfoList")
	public String paymentinfoList(Paymentinfo ser, HttpServletRequest req) throws Exception {

		int offset = 0; // 记录偏移量
		int counts = 0; // 总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
		} catch (Exception e) {
		}
		int pageSize = 10; // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数

		counts = paymentinfoService.getCount(ser);
		List<Paymentinfo> paymentinfoList = paymentinfoService.queryPaymentinfoList(ser, page); // 查询所有缴费信息

		req.setAttribute("paymentinfoList", paymentinfoList);

		/** 分页代码开始 **/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize; // 计算总页数
		req.setAttribute("pageItem", pageSize); // 每页记录数
		req.setAttribute("pageTotal", page_count); // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1); // 当前页码
		req.setAttribute("pageUrl", "paymentinfoList"); // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/paymentinfo/paymentinfo_Manage";
	}

	// 跳转到添加页面
	@RequestMapping(value = "/paymentinfoToAdd")
	public String paymentinfoToAdd(HttpServletRequest req) throws Exception {

		return "/admin/paymentinfo/paymentinfo_Add";
	}

	// 添加缴费信息
	@RequestMapping(value = "/paymentinfoAdd")
	public String paymentinfoAdd(Paymentinfo paymentinfo, HttpServletRequest req) throws Exception {

		paymentinfo.setTotalamount(Double.parseDouble(paymentinfo.getTuition().toString())
				+ Double.parseDouble(paymentinfo.getDormitoryfee().toString()));

		paymentinfoService.insertPaymentinfo(paymentinfo);
		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "paymentinfoToAdd");
		return "common/succeed";
	}

	// 删除缴费信息
	@RequestMapping(value = "/paymentinfoDel")
	public String paymentinfoDel(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		paymentinfoService.deletePaymentinfo(id);
		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "paymentinfoList");
		return "common/succeed";
	}

	// 跳转到修改页面
	@RequestMapping(value = "/topaymentinfoEdit")
	public String topaymentinfoEdit(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		Paymentinfo paymentinfo = paymentinfoService.queryPaymentinfoById(id);
		req.setAttribute("paymentinfo", paymentinfo);

		return "/admin/paymentinfo/paymentinfo_Edit";
	}

	// 跳转到详情页面
	@RequestMapping(value = "/topaymentinfoView")
	public String topaymentinfoView(HttpServletRequest req) throws Exception {
		int id = Integer.parseInt(req.getParameter("id"));
		Paymentinfo paymentinfo = paymentinfoService.queryPaymentinfoById(id);
		req.setAttribute("paymentinfo", paymentinfo);
		return "/admin/paymentinfo/paymentinfo_View";
	}

	// 修改缴费信息
	@RequestMapping(value = "/paymentinfoEdit")
	public String paymentinfoEdit(Paymentinfo paymentinfo, HttpServletRequest req) throws Exception {

		paymentinfoService.updatePaymentinfo(paymentinfo);

		req.setAttribute("message", "操作成功");
		req.setAttribute("path", "paymentinfoList");
		return "common/succeed";
	}

}
