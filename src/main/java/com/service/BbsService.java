package com.service;
import java.util.List;

import com.model.Bbs;
import com.util.PageBean;

public interface BbsService{
	
	//查询多条记录
	public List<Bbs> queryBbsList(Bbs bbs,PageBean page) throws Exception;
 
	//添加
	public int insertBbs(Bbs bbs) throws Exception ;
	
	//根据ID删除
	public int deleteBbs(int id) throws Exception ;
	
	//更新
	public int updateBbs(Bbs bbs) throws Exception ;
	
	//根据ID查询单条数据
	public Bbs queryBbsById(int id) throws Exception ;
	
	//得到记录总数
	int getCount(Bbs bbs);

}

