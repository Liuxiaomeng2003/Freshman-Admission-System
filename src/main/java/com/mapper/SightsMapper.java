package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.Sights;

public interface SightsMapper {

	//返回所有记录
	public List<Sights> findSightsList();
	
	//查询多条记录
	public List<Sights> query(Map<String,Object> inputParam);
	
	//得到记录总数
	int getCount(Map<String,Object> inputParam);
	
	//添加
	public int insertSights(Sights sights);

	//根据ID删除
	public int deleteSights(int id);
	
	//更新
	public int updateSights(Sights sights);
	
	//根据ID得到对应的记录
	public Sights querySightsById(int id);
	
}

