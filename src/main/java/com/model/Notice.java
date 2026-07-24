package com.model;
import java.util.List;

/**
* (notice)通知实体类
*/
public class Notice extends ComData{
	
	private static final long serialVersionUID = 222443464622825L;
	private Integer id;    //ID
	private String nmemo;    //通知内容

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNmemo() {
		return nmemo;
	}

	public void setNmemo(String nmemo) {
		this.nmemo = nmemo;
	}

}

