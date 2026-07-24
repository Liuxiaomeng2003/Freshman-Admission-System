package com.service;
import java.util.List;

import com.model.About;
import com.util.PageBean;

public interface AboutService{
	
	//查询多条记录
	public List<About> queryAboutList(About about,PageBean page) throws Exception;
 
	//添加
	public int insertAbout(About about) throws Exception ;
	
	//根据ID删除
	public int deleteAbout(int id) throws Exception ;
	
	//更新
	public int updateAbout(About about) throws Exception ;
	
	//根据ID查询单条数据
	public About queryAboutById(int id) throws Exception ;
	
	//得到记录总数
	int getCount(About about);

}

