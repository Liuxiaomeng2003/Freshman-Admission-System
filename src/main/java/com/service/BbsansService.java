package com.service;
import java.util.List;

import com.model.Bbsans;
import com.util.PageBean;

public interface BbsansService{
	
	//查询多条记录
	public List<Bbsans> queryBbsansList(Bbsans bbsans,PageBean page) throws Exception;
 
	//添加
	public int insertBbsans(Bbsans bbsans) throws Exception ;
	
	//根据ID删除
	public int deleteBbsans(int id) throws Exception ;
	
	//更新
	public int updateBbsans(Bbsans bbsans) throws Exception ;
	
	//根据ID查询单条数据
	public Bbsans queryBbsansById(int id) throws Exception ;
	
	//得到记录总数
	int getCount(Bbsans bbsans);

}

