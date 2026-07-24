package com.controller;

import com.model.About;
import com.service.AboutService;
import com.util.PageBean;
import com.util.removeHTML;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
@Controller
public class AboutAction{

	@Autowired
	private AboutService aboutService;

	//查询所有学校简介
	@RequestMapping(value="/aboutList")
	public String aboutList(About ser,HttpServletRequest req)throws Exception{

		int offset = 0;  //记录偏移量
		int counts = 0;  //总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
		} catch (Exception e) {
		}
		int pageSize = 10;  // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数

		counts=aboutService.getCount(ser);
		List<About> aboutList=aboutService.queryAboutList(ser, page); //查询所有学校简介

		//遍历
		for (About about2 : aboutList) {
			about2.setAmemo(removeHTML.Html2Text(about2.getAmemo()));

		}

		req.setAttribute("aboutList", aboutList);

		/** 分页代码开始**/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize;  // 计算总页数
		req.setAttribute("pageItem", pageSize);  // 每页记录数
		req.setAttribute("pageTotal", page_count);  // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1);  // 当前页码
		req.setAttribute("pageUrl", "aboutList");  // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/about/about_Manage";
	}

	//跳转到添加页面
	@RequestMapping(value="/aboutToAdd")
	public String aboutToAdd(HttpServletRequest req)throws Exception {

		return "/admin/about/about_Add";
	}

	//添加学校简介
	@RequestMapping(value="/aboutAdd")
	public String aboutAdd(About about,HttpServletRequest req)throws Exception{
		aboutService.insertAbout(about);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","aboutToAdd");
		return "common/succeed";
	}

	//删除学校简介
	@RequestMapping(value="/aboutDel")
	public String aboutDel(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		aboutService.deleteAbout(id);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","aboutList");
		return "common/succeed";
	}

	//跳转到修改页面
	@RequestMapping(value="/toaboutEdit")
	public String toaboutEdit(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		About about=aboutService.queryAboutById(id);
		req.setAttribute("about", about);

		return "/admin/about/about_Edit";
	}

	//跳转到详情页面
	@RequestMapping(value="/toaboutView")
	public String toaboutView(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		About about=aboutService.queryAboutById(id);
		req.setAttribute("about", about);
		return "/admin/about/about_View";
	}

	//修改学校简介
	@RequestMapping(value="/aboutEdit")
	public String aboutEdit(About about,HttpServletRequest req)throws Exception{

		aboutService.updateAbout(about);

		req.setAttribute("message","操作成功");
		req.setAttribute("path","aboutList");
		return "common/succeed";
	}

}

