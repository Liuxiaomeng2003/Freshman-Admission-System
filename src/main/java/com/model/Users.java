package com.model;
/**
* (users)用户实体类
*/
public class Users extends ComData{
	
	private static final long serialVersionUID = 284636342463546L;
	private Integer uid;    //用户ID
	private String weix;    //微信昵称
	private String wphoto;    //微信头像
	private String uno;    //学号
	private String uname;    //姓名
	private String sex;    //性别
	private String phone;    //手机号码
	private String address;    //宿舍
	private String special;    //专业
	private String classess;    //班级
	private String utime;    //注册时间
	private String email;  // email

	public Integer getUid() {
		return uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public String getWeix() {
		return weix;
	}

	public void setWeix(String weix) {
		this.weix = weix;
	}

	public String getWphoto() {
		return wphoto;
	}

	public void setWphoto(String wphoto) {
		this.wphoto = wphoto;
	}

	public String getUno() {
		return uno;
	}

	public void setUno(String uno) {
		this.uno = uno;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public String getClassess() {
		return classess;
	}

	public void setClassess(String classess) {
		this.classess = classess;
	}

	public String getUtime() {
		return utime;
	}

	public void setUtime(String utime) {
		this.utime = utime;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}

