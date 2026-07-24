package com.model;
import java.util.List;

/**
* (admin)管理员实体类
*/
public class Admin extends ComData{
	
	private static final long serialVersionUID = 163874441378321L;
	private Integer aid;    //管理员id
	private String lname;    //账号
	private String loginpassword;    //登录密码
	private String adname;    //姓名
	private String gender;    //性别
	private String phone;    //手机号码
	private String arole;    //身份

	public Integer getAid() {
		return aid;
	}

	public void setAid(Integer aid) {
		this.aid = aid;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getLoginpassword() {
		return loginpassword;
	}

	public void setLoginpassword(String loginpassword) {
		this.loginpassword = loginpassword;
	}

	public String getAdname() {
		return adname;
	}

	public void setAdname(String adname) {
		this.adname = adname;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getArole() {
		return arole;
	}

	public void setArole(String arole) {
		this.arole = arole;
	}

}

