package com.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.util.ResourceUtils;

/**
*
* @author Administrator
*
*/
public class ComUtil {

	//文件上传路径
	public static final String UPLOAD_PATH = "src/main/resources/static/upload/";

	//登录用户

	//判断是否登录
	public static boolean isLoginUser(HttpServletRequest request)
	{
		return isLoginByKey(request,"uid");
	}

	public static int getLoginUid(HttpServletRequest request)
	{
		return Integer.parseInt(getLoginByKey(request,"uid"));
	}

	public static int getLoginuid(HttpServletRequest req)
	{
		return Integer.parseInt(req.getParameter("uuid"));
	}

	public static boolean isLoginAdmin(HttpServletRequest request)
	{
		return isLoginByKey(request,"adminId");
	}

	public static int getLoginAid(HttpServletRequest request)
	{
		return Integer.parseInt(getLoginByKey(request,"adminId"));
	}

	public static String getLoginAName(HttpServletRequest request)
	{
		return  getLoginByKey(request,"adminLname");
	}

	public static String getLoginRole(HttpServletRequest request)
	{
		return  getLoginByKey(request,"role");
	}

	public static String getono()
	{
		Random r = new Random();
		int ran1 = r.nextInt(100000);
		String str = String.format("%06d", ran1);
		return new Date().getTime()+str;
	}

	public static String gurl(String url,int t)
	{
		if(t==0)
		{
			return url.replace("?", "-").replace("&", "|").replace("=", "*");
		}
		else
		{
			return url.replace("-", "?").replace("|", "&").replace("*", "=");
		}
	}

	public static String getUrl(HttpServletRequest request)
	{
		return request.getScheme() +"://"+request.getServerName()+":"+request.getServerPort()+ request.getContextPath();
	}

	public static String md5(String dataStr) {
		try {
			String slat = "&%5123***&&%%$$#@";
			dataStr = dataStr + slat;
			MessageDigest m = MessageDigest.getInstance("MD5");
			m.update(dataStr.getBytes("UTF8"));
			byte s[] = m.digest();
			String result = "";
			for (int i = 0; i < s.length; i++) {
				result += Integer.toHexString((0x000000FF & s[i]) | 0xFFFFFF00).substring(6);
			}
			return result;
			} catch (Exception e) {
			e.printStackTrace();
		}

		return cmd5(dataStr);
	}

	public static String cmd5(String dataStr) {
		byte[] secretBytes = null;
		try {
			secretBytes = MessageDigest.getInstance("md5").digest(
			dataStr.getBytes());
			} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException("没有这个md5算法！");
		}
		String md5code = new BigInteger(1, secretBytes).toString(16);
		for (int i = 0; i < 32 - md5code.length(); i++) {
			md5code = "0" + md5code;
		}
		return md5code;
	}

	//更新图片链接
	public static String dpic(HttpServletRequest request,String pic)
	{
		String url =getUrl(request);
		if(pic != null && !pic.equals(""))
		{
			pic= url+pic;
		}
		return pic;
	}

	public static String getResourceBasePath() {
		// 获取跟目录
		File path = null;
		try {
			path = new File(ResourceUtils.getURL("classpath:").getPath());
			} catch (FileNotFoundException e) {
			// nothing to do
		}
		if (path == null || !path.exists()) {
			path = new File("");
		}

		String pathStr = path.getAbsolutePath();
		// 如果是在eclipse中运行，则和target同级目录,如果是jar部署到服务器，则默认和jar包同级
		//pathStr = pathStr.replace("\\target\\classes", "");

		return pathStr+"\\static\\upload";
	}

	//判断是否登录
	public static boolean isLoginByKey(HttpServletRequest request,String key)
	{
		HttpSession session=request.getSession();
		if(session !=null && session.getAttribute(key) != null)
		{
			return false;
		}
		else
		{
			return  true;
		}
	}

	//取出登录编号
	public static String getLoginByKey(HttpServletRequest request,String key)
	{
		HttpSession session=request.getSession();
		if(session !=null && session.getAttribute(key) != null)
		{
			return session.getAttribute(key).toString();
		}
		else
		{
			return  "0";
		}
	}

	//分页处理
	public static void setPageMap(HttpServletRequest req,int pagenum,int page_count)
	{
		List<Integer> list= new ArrayList<>();
		int begin=pagenum>2?(pagenum-2):1;
		int end= (pagenum+2)>page_count?page_count:(pagenum+2);
		if(end<6){ begin=1;}
		for(int i=begin;i<=end;i++)
		{
			list.add(i);
		}
		req.setAttribute("pageList",list);
		req.setAttribute("curPage",pagenum);
		Map<String, String[]> map = req.getParameterMap();
		String url=req.getRequestURI()+"?_t=0";
		for (String key : map.keySet()) {
			if(key.equals("pager.offset") || key.equals("_t"))
			{

			}
			else
			{
				String[] values = map.get(key);
				if (values != null) {
					try {
						url+="&"+key+"="+URLEncoder.encode(String.join(",",values),"utf-8");
						} catch (UnsupportedEncodingException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}
		req.setAttribute("pUrl",url);
	}
	//通过实体更新map
	public static <T> void setModelMap(Map<String, Object> map,T t)
	{
		if (t != null) {
			Field[] fields=t.getClass().getDeclaredFields();

			for(Field field : fields)
			{
				field.setAccessible(true);
				try {
					map.put(field.getName(),field.get(t));
					} catch (IllegalArgumentException | IllegalAccessException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

}

