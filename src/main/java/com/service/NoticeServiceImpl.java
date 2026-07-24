package com.service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.NoticeMapper;
import com.model.Notice;
import com.util.PageBean;
@Service
public class NoticeServiceImpl implements NoticeService{
        
	@Autowired
	private NoticeMapper noticeMapper;

	//查询多条记录
	public List<Notice> queryNoticeList(Notice notice,PageBean page) throws Exception {
		Map<String, Object> map =getQueryMap(notice, page);
		
		List<Notice> getNotice = noticeMapper.query(map);
		
		return getNotice;
	}
	
	//得到记录总数
	@Override
	public int getCount(Notice notice) {
		Map<String, Object> map = getQueryMap(notice, null);
		int count = noticeMapper.getCount(map);
		return count;
	}
	
	private Map<String, Object> getQueryMap(Notice notice,PageBean page){
		Map<String, Object> map = new HashMap<String, Object>();
		if(notice!=null){
			map.put("id", notice.getId());
			map.put("nmemo", notice.getNmemo());
			map.put("sort", notice.getSort());
			map.put("condition", notice.getCondition());

		}
		PageBean.setPageMap(map, page);
		return map;
	}
		
	//添加
	public int insertNotice(Notice notice) throws Exception {
		return noticeMapper.insertNotice(notice);
	}

	//根据ID删除
	public int deleteNotice(int id) throws Exception {
		return noticeMapper.deleteNotice(id);
	}

	//更新
	public int updateNotice(Notice notice) throws Exception {
		return noticeMapper.updateNotice(notice);
	}
	
	//根据ID得到对应的记录
	public Notice queryNoticeById(int id) throws Exception {
		Notice po =  noticeMapper.queryNoticeById(id);
		return po;
	}
}

