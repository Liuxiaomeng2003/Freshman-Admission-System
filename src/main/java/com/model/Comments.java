package com.model;
import java.util.List;

/**
* (comments)留言实体类
*/
public class Comments extends ComData{
	
	private static final long serialVersionUID = 114283782136142L;
	private Integer id;    //留言ID
	private Integer uid;    //用户ID
	private String cmemo;    //留言内容
	private String ctime;    //留言时间
	private String canswer;    //管理员回复
	private String catime;    //回复时间

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getUid() {
		return uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public String getCmemo() {
		return cmemo;
	}

	public void setCmemo(String cmemo) {
		this.cmemo = cmemo;
	}

	public String getCtime() {
		return ctime;
	}

	public void setCtime(String ctime) {
		this.ctime = ctime;
	}

	public String getCanswer() {
		return canswer;
	}

	public void setCanswer(String canswer) {
		this.canswer = canswer;
	}

	public String getCatime() {
		return catime;
	}

	public void setCatime(String catime) {
		this.catime = catime;
	}

}

