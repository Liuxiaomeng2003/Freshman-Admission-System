package com.service;
import java.util.List;

import com.model.Comments;
import com.util.PageBean;

public interface CommentsService{
	
	//查询多条记录
	public List<Comments> queryCommentsList(Comments comments,PageBean page) throws Exception;
 
	//添加
	public int insertComments(Comments comments) throws Exception ;
	
	//根据ID删除
	public int deleteComments(int id) throws Exception ;
	
	//更新
	public int updateComments(Comments comments) throws Exception ;
	
	//根据ID查询单条数据
	public Comments queryCommentsById(int id) throws Exception ;
	
	//得到记录总数
	int getCount(Comments comments);

}

