package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.Comments;

public interface CommentsMapper {

	//返回所有记录
	public List<Comments> findCommentsList();
	
	//查询多条记录
	public List<Comments> query(Map<String,Object> inputParam);
	
	//得到记录总数
	int getCount(Map<String,Object> inputParam);
	
	//添加
	public int insertComments(Comments comments);

	//根据ID删除
	public int deleteComments(int id);
	
	//更新
	public int updateComments(Comments comments);
	
	//根据ID得到对应的记录
	public Comments queryCommentsById(int id);
	
}

