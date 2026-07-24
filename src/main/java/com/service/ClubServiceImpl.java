package com.service;

import com.mapper.ClubMapper;
import com.model.Club;
import com.util.PageBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClubServiceImpl implements ClubService {

    @Autowired
    private ClubMapper clubMapper;

    // 查询多条记录
    @Override
    public List<Club> queryClubList(Club club, PageBean page) throws Exception {
        // 在ClubServiceImpl中这样调用：
        Map<String, Object> params = new HashMap<>();
        params.put("cid", club.getCid());
        params.put("cname", club.getCname());
        params.put("category", club.getCategory());
        params.put("cphoto", club.getCphoto());
        params.put("description", club.getDescription());
        params.put("cpeople", club.getCpeople());
        PageBean.setPageMap(params, page);

        List<Club> list = clubMapper.query(params);
        return list;
    }

    // 得到记录总数
    @Override
    public int getCount(Club club) {
        Map<String, Object> map = getQueryMap(club, null);
        int count = clubMapper.getCount(map);
        return count;
    }

    @Override
    public List<Club> getClubsByCategory(String category) throws Exception {
        Map<String, Object> params = new HashMap<>();
        params.put("category", category);
        return clubMapper.query(params);  // 需确保Mapper的query方法支持按category过滤
    }

    @Override
    public List<Club> getClubsByCreator(int creatorId) throws Exception {
        throw new UnsupportedOperationException("暂未实现");
    }

    // 构建查询Map
    private Map<String, Object> getQueryMap(Club club, PageBean page) {
        Map<String, Object> map = new HashMap<String, Object>();
        if(club != null){
            map.put("cname", club.getCname());
            map.put("cid", club.getCid());
            map.put("description", club.getDescription());
            map.put("cphoto", club.getCphoto());
            map.put("category", club.getCategory());
            map.put("cpeople", club.getCpeople());
        }
        // 分页参数处理
        PageBean.setPageMap(map, page);
        return map;
    }

    // 添加社团
    @Override
    public int insertClub(Club club) throws Exception {
        return clubMapper.insertClub(club);
    }

    // 根据ID删除
    @Override
    public int deleteClub(Integer cid) throws Exception {  // 改为Integer参数
        return clubMapper.deleteClub(cid);
    }

    // 根据ID查询详情
    @Override
    public Club queryClubById(int cid) throws Exception {
        Club club = clubMapper.queryClubById(cid);
        return club;
    }
    // 更新社团信息
    @Override
    public int updateClub(Club club) throws Exception {
        return clubMapper.updateClub(club);
    }



}