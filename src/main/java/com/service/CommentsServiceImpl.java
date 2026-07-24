package com.service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.CommentsMapper;
import com.model.Comments;
import com.util.PageBean;
@Service
public class CommentsServiceImpl implements CommentsService{
        
	@Autowired
	private CommentsMapper commentsMapper;

	//查询多条记录
	public List<Comments> queryCommentsList(Comments comments,PageBean page) throws Exception {
		Map<String, Object> map =getQueryMap(comments, page);
		
		List<Comments> getComments = commentsMapper.query(map);
		
		return getComments;
	}
	
	//得到记录总数
	@Override
	public int getCount(Comments comments) {
		Map<String, Object> map = getQueryMap(comments, null);
		int count = commentsMapper.getCount(map);
		return count;
	}
	
	private Map<String, Object> getQueryMap(Comments comments,PageBean page){
		Map<String, Object> map = new HashMap<String, Object>();
		if(comments!=null){
			map.put("id", comments.getId());
			map.put("uid", comments.getUid());
			map.put("cmemo", comments.getCmemo());
			map.put("ctime", comments.getCtime());
			map.put("canswer", comments.getCanswer());
			map.put("catime", comments.getCatime());
			map.put("sort", comments.getSort());
			map.put("condition", comments.getCondition());

		}
		PageBean.setPageMap(map, page);
		return map;
	}
		
	//添加
	public int insertComments(Comments comments) throws Exception {
		return commentsMapper.insertComments(comments);
	}

	//根据ID删除
	public int deleteComments(int id) throws Exception {
		return commentsMapper.deleteComments(id);
	}

	//更新
	public int updateComments(Comments comments) throws Exception {
		return commentsMapper.updateComments(comments);
	}
	
	//根据ID得到对应的记录
	public Comments queryCommentsById(int id) throws Exception {
		Comments po =  commentsMapper.queryCommentsById(id);
		return po;
	}
}

