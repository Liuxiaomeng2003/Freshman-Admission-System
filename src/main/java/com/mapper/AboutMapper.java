package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.About;

public interface AboutMapper {

	//返回所有记录
	public List<About> findAboutList();
	
	//查询多条记录
	public List<About> query(Map<String,Object> inputParam);
	
	//得到记录总数
	int getCount(Map<String,Object> inputParam);
	
	//添加
	public int insertAbout(About about);

	//根据ID删除
	public int deleteAbout(int id);
	
	//更新
	public int updateAbout(About about);
	
	//根据ID得到对应的记录
	public About queryAboutById(int id);
	
}

