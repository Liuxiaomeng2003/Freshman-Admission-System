package com.model;
import java.util.List;

/**
* (sights)建筑实体类
*/
public class Sights extends ComData{
	
	private static final long serialVersionUID = 331768855547831L;
	private Integer id;    //建筑ID
	private String stitle;    //建筑名称
	private String sphoto;    //图片
	private String smemo;    //建筑介绍
	private String jing;    //经度
	private String wei;    //纬度

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStitle() {
		return stitle;
	}

	public void setStitle(String stitle) {
		this.stitle = stitle;
	}

	public String getSphoto() {
		return sphoto;
	}

	public void setSphoto(String sphoto) {
		this.sphoto = sphoto;
	}

	public String getSmemo() {
		return smemo;
	}

	public void setSmemo(String smemo) {
		this.smemo = smemo;
	}

	public String getJing() {
		return jing;
	}

	public void setJing(String jing) {
		this.jing = jing;
	}

	public String getWei() {
		return wei;
	}

	public void setWei(String wei) {
		this.wei = wei;
	}

}

