package com.service;
import java.util.List;

import com.model.Notice;
import com.util.PageBean;

public interface NoticeService{
	
	//查询多条记录
	public List<Notice> queryNoticeList(Notice notice,PageBean page) throws Exception;
 
	//添加
	public int insertNotice(Notice notice) throws Exception ;
	
	//根据ID删除
	public int deleteNotice(int id) throws Exception ;
	
	//更新
	public int updateNotice(Notice notice) throws Exception ;
	
	//根据ID查询单条数据
	public Notice queryNoticeById(int id) throws Exception ;
	
	//得到记录总数
	int getCount(Notice notice);

}

