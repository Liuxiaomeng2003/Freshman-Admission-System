package com.service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.BbsMapper;
import com.model.Bbs;
import com.util.PageBean;
@Service
public class BbsServiceImpl implements BbsService{
        
	@Autowired
	private BbsMapper bbsMapper;

	//查询多条记录
	public List<Bbs> queryBbsList(Bbs bbs,PageBean page) throws Exception {
		Map<String, Object> map =getQueryMap(bbs, page);
		
		List<Bbs> getBbs = bbsMapper.query(map);
		
		return getBbs;
	}
	
	//得到记录总数
	@Override
	public int getCount(Bbs bbs) {
		Map<String, Object> map = getQueryMap(bbs, null);
		int count = bbsMapper.getCount(map);
		return count;
	}
	
	private Map<String, Object> getQueryMap(Bbs bbs,PageBean page){
		Map<String, Object> map = new HashMap<String, Object>();
		if(bbs!=null){
			map.put("bid", bbs.getBid());
			map.put("btitle", bbs.getBtitle());
			map.put("bmemo", bbs.getBmemo());
			map.put("nclick", bbs.getNclick());
			map.put("uid", bbs.getUid());
			map.put("btime", bbs.getBtime());
			map.put("sort", bbs.getSort());
			map.put("condition", bbs.getCondition());

		}
		PageBean.setPageMap(map, page);
		return map;
	}
		
	//添加
	public int insertBbs(Bbs bbs) throws Exception {
		return bbsMapper.insertBbs(bbs);
	}

	//根据ID删除
	public int deleteBbs(int id) throws Exception {
		return bbsMapper.deleteBbs(id);
	}

	//更新
	public int updateBbs(Bbs bbs) throws Exception {
		return bbsMapper.updateBbs(bbs);
	}
	
	//根据ID得到对应的记录
	public Bbs queryBbsById(int id) throws Exception {
		Bbs po =  bbsMapper.queryBbsById(id);
		return po;
	}
}

