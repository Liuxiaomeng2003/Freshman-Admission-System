package com.controller;

import com.model.Club;
import com.service.ClubService;
import com.util.PageBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class ClubAction {

    @Autowired
    private ClubService clubService;

    // 查询所有社团（分页+条件）
    @RequestMapping(value="/clubsList")
    public String clubList(Club ser, HttpServletRequest req) throws Exception {
        // 分页处理
        int offset = 0;
        try {
            offset = Integer.parseInt(req.getParameter("pager.offset"));
        } catch (Exception e) {}

        int pageSize = 10;
        PageBean page = new PageBean(offset);
        page.setPageSize(pageSize);

        // 数据查询
        int counts = clubService.getCount(ser);
        List<Club> clubList = clubService.queryClubList(ser, page);
        int currentPageNumber = (offset / pageSize) + 1;//页码计算：offset=10 → (10/10)+1 = 第2页
        // 返回结果
        req.setAttribute("clubList", clubList);// 当前页数据列表
        req.setAttribute("itemSize", counts);// 总记录数
        req.setAttribute("pageTotal", (counts + pageSize - 1) / pageSize);// 总页数
        req.setAttribute("pageUrl", "clubsList");// 分页链接基础路径
        req.setAttribute("currentPageNumber", currentPageNumber);  // 传递当前页码
        req.setAttribute("pageItem", pageSize);                   // 传递每页条数


        return "admin/club/club_Manage";
    }

    // 跳转到添加页面
    @RequestMapping(value="/clubsToAdd")
    public String clubToAdd(HttpServletRequest req) throws Exception {
        return "admin/club/club_Add";
    }

    // 添加社团
    @RequestMapping(value="/clubsAdd", method= RequestMethod.POST)
    public String clubAdd(Club club, HttpServletRequest req) throws Exception {
        clubService.insertClub(club);
        req.setAttribute("message", "操作成功");
        req.setAttribute("path", "clubToAdd");
        return "admin/club/club_View";
    }

    // 删除社团
    @RequestMapping(value="/clubsDel")
    public String bbsDel(HttpServletRequest req)throws Exception{
        int cid = Integer.parseInt(req.getParameter("cid"));
        clubService.deleteClub(cid);
        req.setAttribute("message","操作成功");
        req.setAttribute("path","clubsList");
        return "common/succeed";
    }

    // 跳转到修改页面
    @RequestMapping(value="/toclubsEdit")
    public String toclubEdit(HttpServletRequest req) throws Exception {
        int cid = Integer.parseInt(req.getParameter("cid"));
        Club club = clubService.queryClubById(cid);
        req.setAttribute("club", club);
        return "admin/club/club_Edit";
        // 检查是否为 null
    }

    // 跳转到详情页面
    @RequestMapping(value="/toclubsView",method =RequestMethod.GET)
    public String toclubView(HttpServletRequest req) throws Exception {
        int cid = Integer.parseInt(req.getParameter("cid"));
        Club club = clubService.queryClubById(cid);
        req.setAttribute("club", club);
        return "admin/club/club_View";
    }

    // 修改社团信息
    @RequestMapping(value="/clubsEdit",method = RequestMethod.POST)
    public String clubEdit(Club club, HttpServletRequest req) throws Exception {
        clubService.updateClub(club);
        req.setAttribute("message", "操作成功");
        req.setAttribute("path", "clubsList");
        return "common/succeed";
    }
}