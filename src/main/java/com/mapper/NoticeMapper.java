package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.Notice;

public interface NoticeMapper {

	//返回所有记录
	public List<Notice> findNoticeList();
	
	//查询多条记录
	public List<Notice> query(Map<String,Object> inputParam);
	
	//得到记录总数
	int getCount(Map<String,Object> inputParam);
	
	//添加
	public int insertNotice(Notice notice);

	//根据ID删除
	public int deleteNotice(int id);
	
	//更新
	public int updateNotice(Notice notice);
	
	//根据ID得到对应的记录
	public Notice queryNoticeById(int id);
	
}

