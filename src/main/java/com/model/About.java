package com.model;
import java.util.List;

/**
* (about)学校简介实体类
*/
public class About extends ComData{
	
	private static final long serialVersionUID = 854775172175273L;
	private Integer id;    //ID
	private String title;    //标题
	private String amemo;    //内容

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAmemo() {
		return amemo;
	}

	public void setAmemo(String amemo) {
		this.amemo = amemo;
	}

}

