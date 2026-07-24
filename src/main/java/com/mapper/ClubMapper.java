package com.mapper;

import com.model.Club;
import java.util.List;
import java.util.Map;


public interface ClubMapper {

    /**
     * 查询多条记录（动态条件+分页）
     * @param inputParam 包含：
     *        - cname: 社团名称模糊查询
     *        - cid: 社团编号精确查询
     *        - category: 分类筛选
     *        - creatorUid: 创建者ID
     *        - start: 分页起始位置
     *        - pageSize: 每页数量
     *        - orderField: 排序字段
     *        - orderDirection: 排序方向
     */
    List<Club> query(Map<String, Object> inputParam);

    /**
     * 获取记录总数（动态条件）
     * @param inputParam 同query方法参数
     */
    int getCount(Map<String, Object> inputParam);

    /**
     * 添加社团（返回主键）
     * @return 受影响行数
     */
    int insertClub(Club club);

    /**
     * 根据ID删除
     */
    int deleteClub(Integer cid);

    /**
     * 更新社团信息
     */
    int updateClub(Club club);

    /**
     * 根据ID查询详情
     */
    Club queryClubById(int cid);

    /**
     * 获取所有社团（简单列表）
     */
    List<Club> findClubList();
}