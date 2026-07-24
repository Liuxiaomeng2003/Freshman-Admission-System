package com.model;

import java.util.List;

/**
 * (bbs)帖子实体类
 */
public class Bbs extends ComData {

	private static final long serialVersionUID = 643382244261521L;
	private Integer bid; // 帖子ID
	private String btitle; // 帖子标题
	private String bmemo; // 帖子内容
	private Integer nclick; // 点击量
	private Integer uid; // 用户ID
	private String btime; // 发布时间
	private List<Bbsans> ans; // 评论

	public Integer getBid() {
		return bid;
	}

	public void setBid(Integer bid) {
		this.bid = bid;
	}

	public String getBtitle() {
		return btitle;
	}

	public void setBtitle(String btitle) {
		this.btitle = btitle;
	}

	public String getBmemo() {
		return bmemo;
	}

	public void setBmemo(String bmemo) {
		this.bmemo = bmemo;
	}

	public Integer getNclick() {
		return nclick;
	}

	public void setNclick(Integer nclick) {
		this.nclick = nclick;
	}

	public Integer getUid() {
		return uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public String getBtime() {
		return btime;
	}

	public void setBtime(String btime) {
		this.btime = btime;
	}

	public List<Bbsans> getAns() {
		return ans;
	}

	public void setAns(List<Bbsans> ans) {
		this.ans = ans;
	}

}
