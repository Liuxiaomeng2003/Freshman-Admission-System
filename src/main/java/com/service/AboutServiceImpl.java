package com.service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.AboutMapper;
import com.model.About;
import com.util.PageBean;
@Service
public class AboutServiceImpl implements AboutService{
        
	@Autowired
	private AboutMapper aboutMapper;

	//查询多条记录
	public List<About> queryAboutList(About about,PageBean page) throws Exception {
		Map<String, Object> map =getQueryMap(about, page);
		
		List<About> getAbout = aboutMapper.query(map);
		
		return getAbout;
	}
	
	//得到记录总数
	@Override
	public int getCount(About about) {
		Map<String, Object> map = getQueryMap(about, null);
		int count = aboutMapper.getCount(map);
		return count;
	}
	
	private Map<String, Object> getQueryMap(About about,PageBean page){
		Map<String, Object> map = new HashMap<String, Object>();
		if(about!=null){
			map.put("id", about.getId());
			map.put("title", about.getTitle());
			map.put("amemo", about.getAmemo());
			map.put("sort", about.getSort());
			map.put("condition", about.getCondition());

		}
		PageBean.setPageMap(map, page);
		return map;
	}
		
	//添加
	public int insertAbout(About about) throws Exception {
		return aboutMapper.insertAbout(about);
	}

	//根据ID删除
	public int deleteAbout(int id) throws Exception {
		return aboutMapper.deleteAbout(id);
	}

	//更新
	public int updateAbout(About about) throws Exception {
		return aboutMapper.updateAbout(about);
	}
	
	//根据ID得到对应的记录
	public About queryAboutById(int id) throws Exception {
		About po =  aboutMapper.queryAboutById(id);
		return po;
	}
}

