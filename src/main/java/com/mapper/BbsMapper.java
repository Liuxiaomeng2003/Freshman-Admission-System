package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.Bbs;

public interface BbsMapper {

	//返回所有记录
	public List<Bbs> findBbsList();
	
	//查询多条记录
	public List<Bbs> query(Map<String,Object> inputParam);
	
	//得到记录总数
	int getCount(Map<String,Object> inputParam);
	
	//添加
	public int insertBbs(Bbs bbs);

	//根据ID删除
	public int deleteBbs(int id);
	
	//更新
	public int updateBbs(Bbs bbs);
	
	//根据ID得到对应的记录
	public Bbs queryBbsById(int id);
	
}

