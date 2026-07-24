package com.service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.BbsansMapper;
import com.model.Bbsans;
import com.util.PageBean;
@Service
public class BbsansServiceImpl implements BbsansService{
        
	@Autowired
	private BbsansMapper bbsansMapper;

	//查询多条记录
	public List<Bbsans> queryBbsansList(Bbsans bbsans,PageBean page) throws Exception {
		Map<String, Object> map =getQueryMap(bbsans, page);
		
		List<Bbsans> getBbsans = bbsansMapper.query(map);
		
		return getBbsans;
	}
	
	//得到记录总数
	@Override
	public int getCount(Bbsans bbsans) {
		Map<String, Object> map = getQueryMap(bbsans, null);
		int count = bbsansMapper.getCount(map);
		return count;
	}
	
	private Map<String, Object> getQueryMap(Bbsans bbsans,PageBean page){
		Map<String, Object> map = new HashMap<String, Object>();
		if(bbsans!=null){
			map.put("id", bbsans.getId());
			map.put("bid", bbsans.getBid());
			map.put("uid", bbsans.getUid());
			map.put("answer", bbsans.getAnswer());
			map.put("atime", bbsans.getAtime());
			map.put("sort", bbsans.getSort());
			map.put("condition", bbsans.getCondition());

		}
		PageBean.setPageMap(map, page);
		return map;
	}
		
	//添加
	public int insertBbsans(Bbsans bbsans) throws Exception {
		return bbsansMapper.insertBbsans(bbsans);
	}

	//根据ID删除
	public int deleteBbsans(int id) throws Exception {
		return bbsansMapper.deleteBbsans(id);
	}

	//更新
	public int updateBbsans(Bbsans bbsans) throws Exception {
		return bbsansMapper.updateBbsans(bbsans);
	}
	
	//根据ID得到对应的记录
	public Bbsans queryBbsansById(int id) throws Exception {
		Bbsans po =  bbsansMapper.queryBbsansById(id);
		return po;
	}
}

