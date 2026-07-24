package com.service;

import com.model.Club;
import com.util.PageBean;

import java.util.List;

public interface ClubService {

    // 查询多条记录(带分页)
    public List<Club> queryClubList(Club club, PageBean page) throws Exception;

    // 添加社团
    public int insertClub(Club club) throws Exception;

    // 根据ID删除
    public int deleteClub(Integer cid) throws Exception;

    // 更新社团信息
    public int updateClub(Club club) throws Exception;

    // 根据ID查询单条数据
    public Club queryClubById(int cid) throws Exception;

    // 得到记录总数(用于分页)
    public int getCount(Club club);

    // 以下是社团管理特有的方法
    public List<Club> getClubsByCategory(String category) throws Exception;

    public List<Club> getClubsByCreator(int creatorId) throws Exception;
}