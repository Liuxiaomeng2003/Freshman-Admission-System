package com.controller;

import com.model.Sights;
import com.service.SightsService;
import com.util.PageBean;
import com.util.removeHTML;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
@Controller
public class SightsAction{
	
	@Autowired
	private SightsService sightsService;
	
	//查询所有建筑
	@RequestMapping(value="/sightsList")
	public String sightsList(Sights ser,HttpServletRequest req)throws Exception{
		
		int offset = 0;  //记录偏移量
		int counts = 0;  //总记录数
		try {
			offset = Integer.parseInt(req.getParameter("pager.offset"));
			} catch (Exception e) {
		}
		int pageSize = 10;  // 每页显示条记录数
		PageBean page = new PageBean(offset); // 实例化分页类
		page.setPageSize(pageSize); // 设置每页显示记录数
		
		counts=sightsService.getCount(ser);
		List<Sights> sightsList=sightsService.querySightsList(ser, page); //查询所有建筑
		
		//遍历
		for (Sights sights2 : sightsList) {
			sights2.setSmemo(removeHTML.Html2Text(sights2.getSmemo()));

		}

		req.setAttribute("sightsList", sightsList);
		
		/** 分页代码开始**/
		req.setAttribute("itemSize", counts); // 总记录数
		int page_count = (counts + pageSize - 1) / pageSize;  // 计算总页数
		req.setAttribute("pageItem", pageSize);  // 每页记录数
		req.setAttribute("pageTotal", page_count);  // 总页数
		req.setAttribute("currentPageNumber", (offset / pageSize) + 1);  // 当前页码
		req.setAttribute("pageUrl", "sightsList");  // 跳转路径
		/** 分页代码 结束 **/
		return "/admin/sights/sights_Manage";
	}
	
	//跳转到添加页面
	@RequestMapping(value="/sightsToAdd")
	public String sightsToAdd(HttpServletRequest req)throws Exception {
		
		return "/admin/sights/sights_Add";
	}
		
	//添加建筑
	@RequestMapping(value="/sightsAdd")
	public String sightsAdd(Sights sights,HttpServletRequest req)throws Exception{
		sightsService.insertSights(sights);
		req.setAttribute("message","操作成功");//req.setAttribute()方法传递给Thymeleaf模板
		req.setAttribute("path","sightsToAdd");
		return "common/succeed";
	}

	//删除建筑
	@RequestMapping(value="/sightsDel")
	public String sightsDel(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		sightsService.deleteSights(id);
		req.setAttribute("message","操作成功");
		req.setAttribute("path","sightsList");
		return "common/succeed";
	}
	
	//跳转到修改页面
	@RequestMapping(value="/tosightsEdit")
	public String tosightsEdit(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Sights sights=sightsService.querySightsById(id);
		req.setAttribute("sights", sights);
		
		return "/admin/sights/sights_Edit";
	}
	
	//跳转到详情页面
	@RequestMapping(value="/tosightsView")
	public String tosightsView(HttpServletRequest req)throws Exception{
		int id = Integer.parseInt(req.getParameter("id"));
		Sights sights=sightsService.querySightsById(id);
		req.setAttribute("sights", sights);
		return "/admin/sights/sights_View";
	}
	
	//修改建筑
	@RequestMapping(value="/sightsEdit")
	public String sightsEdit(Sights sights,HttpServletRequest req)throws Exception{
			
		sightsService.updateSights(sights);
		
		req.setAttribute("message","操作成功");
		req.setAttribute("path","sightsList");
		return "common/succeed";
	}
			
}

