package com.service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.SightsMapper;
import com.model.Sights;
import com.util.PageBean;
@Service
public class SightsServiceImpl implements SightsService{
        
	@Autowired
	private SightsMapper sightsMapper;

	//查询多条记录
	public List<Sights> querySightsList(Sights sights,PageBean page) throws Exception {
		Map<String, Object> map =getQueryMap(sights, page);
		
		List<Sights> getSights = sightsMapper.query(map);
		
		return getSights;
	}
	
	//得到记录总数
	@Override
	public int getCount(Sights sights) {
		Map<String, Object> map = getQueryMap(sights, null);
		int count = sightsMapper.getCount(map);
		return count;
	}
	
	private Map<String, Object> getQueryMap(Sights sights,PageBean page){
		Map<String, Object> map = new HashMap<String, Object>();
		if(sights!=null){
			map.put("id", sights.getId());
			map.put("stitle", sights.getStitle());
			map.put("sphoto", sights.getSphoto());
			map.put("smemo", sights.getSmemo());
			map.put("jing", sights.getJing());
			map.put("wei", sights.getWei());
			map.put("sort", sights.getSort());
			map.put("condition", sights.getCondition());

		}
		PageBean.setPageMap(map, page);
		return map;
	}
		
	//添加
	public int insertSights(Sights sights) throws Exception {
		return sightsMapper.insertSights(sights);
	}

	//根据ID删除
	public int deleteSights(int id) throws Exception {
		return sightsMapper.deleteSights(id);
	}

	//更新
	public int updateSights(Sights sights) throws Exception {
		return sightsMapper.updateSights(sights);
	}
	
	//根据ID得到对应的记录
	public Sights querySightsById(int id) throws Exception {
		Sights po =  sightsMapper.querySightsById(id);
		return po;
	}
}

