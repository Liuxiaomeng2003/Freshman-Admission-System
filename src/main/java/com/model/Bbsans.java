package com.model;
import java.util.List;

/**
* (bbsans)帖子回复实体类
*/
public class Bbsans extends ComData{
	
	private static final long serialVersionUID = 768355614873313L;
	private Integer id;    //ID
	private Integer bid;    //帖子ID
	private Integer uid;    //用户ID
	private String answer;    //回复内容
	private String atime;    //回复时间

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getBid() {
		return bid;
	}

	public void setBid(Integer bid) {
		this.bid = bid;
	}

	public Integer getUid() {
		return uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public String getAtime() {
		return atime;
	}

	public void setAtime(String atime) {
		this.atime = atime;
	}

}

