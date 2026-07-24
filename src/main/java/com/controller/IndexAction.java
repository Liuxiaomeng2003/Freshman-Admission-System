package com.controller;

import com.model.*;
import com.service.*;
import com.util.PageBean;
import com.util.removeHTML;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
public class IndexAction {

	@Autowired
	private BbsService bbsService;

	@Autowired
	private BbsansService bbsansService;

	@Autowired
	private CommentsService commentsService;

	@Autowired
	private NoticeService noticeService;

	@Autowired
	private SightsService sightsService;

	@Autowired
	private UsersService usersService;

	@Autowired
	private AboutService aboutService;

	@Autowired
	private ClubService clubService;  // 确保 ClubService 已导入

	@Autowired
	private PaymentinfoService paymentinfoService;

	@RequestMapping("/")
	public String index(HttpServletResponse response) {
		return "login"; // 重定向到首页
	}

	// 后台首页
	@RequestMapping(value = "/adminindex")
	public String adminindex(HttpServletRequest request) throws Exception {
		return "admin/index"; // 跳转到后台首页
	}

	// 后台右侧页面
	@RequestMapping(value = "/toright")
	public String toright(HttpServletRequest request) throws Exception {
		// 统计各类数据
		int userCount = usersService.queryUsersList(null, null).size();
		int sightCount = sightsService.querySightsList(null, null).size();
		int paymentCount = paymentinfoService.queryPaymentinfoList(null, null).size();
		int bbsCount = bbsService.queryBbsList(null, null).size();

		// 传递到前端
		request.setAttribute("userCount", userCount);
		request.setAttribute("sightCount", sightCount);
		request.setAttribute("paymentCount", paymentCount);
		request.setAttribute("bbsCount", bbsCount);

		return "admin/right";
	}

	// 后台修改密码页面
	@RequestMapping(value = "/toadminpass")
	public String toadminpass(HttpServletRequest request) throws Exception {
		return "admin/admin/pass"; // 跳转到后台修改密码页面
	}

	// 退出登录
	@RequestMapping(value = "/toquit")
	public String toquit(HttpServletRequest req) throws Exception {
		HttpSession session = req.getSession();
		session.invalidate(); // 清除session

		req.setAttribute("message", "退出成功");
		req.setAttribute("path", "/");
		return "common/succeed";
	}

	// 首页
	@RequestMapping(value = "/Index_List")
	@ResponseBody
	public ResData Index_List(HttpServletRequest req) throws Exception {
		ResData res = new ResData();

		// 通知
		List<Notice> noticeList = noticeService.queryNoticeList(null, new PageBean(0, 6));
		res.setData(noticeList);

		return res;
	}

	// 集成微信登录
	@RequestMapping(value = "/users_Add")
	@ResponseBody
	public String users_Add(Users users, HttpServletRequest req) throws Exception {

		String msg = "";

		List<Users> list = usersService.queryUsersList(users, null);

		if (list != null && list.size() > 0) {

		} else {
			usersService.insertUsers(users);
		}
		list = usersService.queryUsersList(users, null);
		Users users2 = list.get(0);
		return users2.getUid().toString() + "|" + users2.getUno();
	}

	// 添加帖子,
	@RequestMapping(value = "/bbs_Add")
	@ResponseBody
	public void bbs_Add(Bbs bbs, HttpServletRequest req) throws Exception {
		bbsService.insertBbs(bbs);
	}

	// 添加帖子回复
	@RequestMapping(value = "/bbsans_Add")
	@ResponseBody
	public void bbsans_Add(Bbsans bbsans, HttpServletRequest req) throws Exception {
		bbsansService.insertBbsans(bbsans);
	}

	// 添加留言
	@RequestMapping(value = "/comments_Add")
	@ResponseBody
	public void comments_Add(Comments comments, HttpServletRequest req) throws Exception {
		commentsService.insertComments(comments);
	}

	// 修改帖子
	@RequestMapping(value = "/bbs_Edit")
	@ResponseBody
	public void bbs_Edit(Bbs bbs, HttpServletRequest req) throws Exception {
		bbsService.updateBbs(bbs); // 修改帖子
	}

	// 修改留言
	@RequestMapping(value = "/comments_Edit")
	@ResponseBody
	public void comments_Edit(Comments comments, HttpServletRequest req) throws Exception {
		commentsService.updateComments(comments); // 修改留言
	}

	// 修改用户
	@RequestMapping(value = "/users_Edit")
	@ResponseBody
	public void users_Edit(Users users, HttpServletRequest req) throws Exception {

		usersService.updateUsers(users);
	}

	// 返回帖子列表
	@RequestMapping(value = "/bbs_List")
	@ResponseBody
	public ResData bbs_List(Bbs bbs, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<Bbs> list = bbsService.queryBbsList(bbs, null); // 查询帖子列表,调用 bbsService.queryBbsList 获取数据

		String f = req.getParameter("f");
		if (f != null && f.equals("2")) {
			for (Bbs bbs2 : list) {
				Bbsans bbsans = new Bbsans();
				bbsans.setBid(bbs2.getBid());
				bbs2.setAns(bbsansService.queryBbsansList(bbsans, null));

				// +1
				bbs2.setNclick(bbs2.getNclick() + 1);
				bbsService.updateBbs(bbs2);
			}

		}

		res.setData(list); // --返回JSON数据 --
		return res;
	}

	// 返回帖子回复列表
	@RequestMapping(value = "/bbsans_List")
	@ResponseBody
	public ResData bbsans_List(Bbsans bbsans, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<Bbsans> list = bbsansService.queryBbsansList(bbsans, null); // 查询帖子回复列表

		res.setData(list); // 返回数据
		return res;
	}

	// 删除
	@RequestMapping(value = "/bbs_Delete")
	@ResponseBody
	public void bbs_Delete(Bbs bbs, HttpServletRequest req) throws Exception {
		bbsService.deleteBbs(bbs.getBid());
	}

	// 返回通知列表
	@RequestMapping(value = "/notice_List")
	@ResponseBody
	public ResData notice_List(Notice notice, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<Notice> list = noticeService.queryNoticeList(notice, null); // 查询通知列表

		res.setData(list); // 返回数据
		return res;
	}

	// comments_Delete
	@RequestMapping(value = "/comments_Delete")
	@ResponseBody
	public void comments_Delete(Comments comments, HttpServletRequest req) throws Exception {
		commentsService.deleteComments(comments.getId());
	}

	// 返回用户列表
	@RequestMapping(value = "/users_List")
	@ResponseBody
	public ResData users_List(Users users, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<Users> list = usersService.queryUsersList(users, null); // 查询用户列表

		res.setData(list); // 返回数据
		return res;
	}

	// 返回学校简介列表
	@RequestMapping(value = "/about_List")
	@ResponseBody
	public ResData about_List(About about, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<About> list = aboutService.queryAboutList(about, null); // 查询学校简介列表

		String f = req.getParameter("f");
		if (f != null && f.equals("1")) {
			// 遍历list
			for (About about2 : list) {
				about2.setAmemo(removeHTML.Html2TextSub(about2.getAmemo(), 50));
			}
		}

		res.setData(list); // 返回数据
		return res;
	}

	// 返回建筑列表
	@RequestMapping(value = "/sights_List")
	@ResponseBody
	public ResData sights_List(Sights sights, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<Sights> list = sightsService.querySightsList(sights, null); // 查询建筑列表

		res.setData(list); // 返回数据
		return res;
	}
	// 返回社团列表
	@RequestMapping(value = "/club_List")
	@ResponseBody
	public ResData club_List(Club club, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		// 查询社团列表（假设 clubService.queryClubList 已实现）
		List<Club> list = clubService.queryClubList(club, null);

		// 处理数据格式（可选，如字段名转换）
		res.setData(list);
		return res;
	}
	// 返回留言列表
	@RequestMapping(value = "/comments_List")
	@ResponseBody
	public ResData comments_List(Comments comments, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<Comments> list = commentsService.queryCommentsList(comments, null); // 查询留言列表

		res.setData(list); // 返回数据
		return res;
	}

	// 返回缴费信息列表
	@RequestMapping(value = "/paymentinfo_List")
	@ResponseBody
	public ResData paymentinfo_List(Paymentinfo paymentinfo, HttpServletRequest req) throws Exception {
		ResData res = new ResData();
		List<Paymentinfo> list = paymentinfoService.queryPaymentinfoList(paymentinfo, null); // 查询缴费信息列表

		res.setData(list); // 返回数据
		return res;
	}

	// 修改缴费信息
	@RequestMapping(value = "/paymentinfo_Edit")
	@ResponseBody
	public void paymentinfo_Edit(Paymentinfo paymentinfo, HttpServletRequest req) throws Exception {

		// 得到当前时间，格式为yyyy-MM-dd HH:mm:ss
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String now = sdf.format(new Date());

		paymentinfo.setPaymenttime(now);

		paymentinfoService.updatePaymentinfo(paymentinfo);
	}

	@RequestMapping(value = "/uploadFile")
	@ResponseBody
	public String uploadFile(@RequestParam("file") MultipartFile data, HttpServletRequest request) throws Exception {
		String fileName = data.getOriginalFilename();
		String newFileName = new Date().getTime() + fileName.substring(fileName.lastIndexOf("."));

		// 设置保存路径
		String saveUrl = System.getProperty("user.dir") + "/target/classes/static/upload/";

		File targetDir = new File(saveUrl);
		if (!targetDir.exists()) {
			targetDir.mkdirs();
		}

		File targetFile = new File(saveUrl, newFileName);

		// 保存文件
		data.transferTo(targetFile);

		// 复制文件到static目录
		String projectRoot = System.getProperty("user.dir");
		String staticUploadPath = projectRoot + "/src/main/resources/static/upload/";

		File staticFolder = new File(staticUploadPath);
		if (!staticFolder.exists()) {
			staticFolder.mkdirs();
		}

		File destFile = new File(staticUploadPath, newFileName);
		Files.copy(targetFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

		return "/upload/" + newFileName;
	}

}
