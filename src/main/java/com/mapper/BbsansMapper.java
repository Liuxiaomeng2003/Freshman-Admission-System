package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.Bbsans;

public interface BbsansMapper {

	//返回所有记录
	public List<Bbsans> findBbsansList();
	
	//查询多条记录
	public List<Bbsans> query(Map<String,Object> inputParam);
	
	//得到记录总数
	int getCount(Map<String,Object> inputParam);
	
	//添加
	public int insertBbsans(Bbsans bbsans);

	//根据ID删除
	public int deleteBbsans(int id);
	
	//更新
	public int updateBbsans(Bbsans bbsans);
	
	//根据ID得到对应的记录
	public Bbsans queryBbsansById(int id);
	
}

