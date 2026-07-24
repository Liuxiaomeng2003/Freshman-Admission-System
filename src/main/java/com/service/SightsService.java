package com.service;
import java.util.List;

import com.model.Sights;
import com.util.PageBean;

public interface SightsService{
	
	//查询多条记录
	public List<Sights> querySightsList(Sights sights,PageBean page) throws Exception;
 
	//添加
	public int insertSights(Sights sights) throws Exception ;
	
	//根据ID删除
	public int deleteSights(int id) throws Exception ;
	
	//更新
	public int updateSights(Sights sights) throws Exception ;
	
	//根据ID查询单条数据
	public Sights querySightsById(int id) throws Exception ;
	
	//得到记录总数
	int getCount(Sights sights);

}

