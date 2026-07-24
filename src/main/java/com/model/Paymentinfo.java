package com.model;
import java.util.List;

/**
* (paymentinfo)缴费信息实体类
*/
public class Paymentinfo extends ComData{
	
	private static final long serialVersionUID = 178227878158878L;
	private Integer id;    //信息id
	private String uno;    //学号
	private Object tuition;    //学费
	private Object dormitoryfee;    //住宿费
	private Object totalamount;    //共计金额
	private String paymentstatus;    //缴纳状态
	private String addtime;    //添加时间
	private String paymenttime;    //缴纳时间

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUno() {
		return uno;
	}

	public void setUno(String uno) {
		this.uno = uno;
	}

	public Object getTuition() {
		return tuition;
	}

	public void setTuition(Object tuition) {
		this.tuition = tuition;
	}

	public Object getDormitoryfee() {
		return dormitoryfee;
	}

	public void setDormitoryfee(Object dormitoryfee) {
		this.dormitoryfee = dormitoryfee;
	}

	public Object getTotalamount() {
		return totalamount;
	}

	public void setTotalamount(Object totalamount) {
		this.totalamount = totalamount;
	}

	public String getPaymentstatus() {
		return paymentstatus;
	}

	public void setPaymentstatus(String paymentstatus) {
		this.paymentstatus = paymentstatus;
	}

	public String getAddtime() {
		return addtime;
	}

	public void setAddtime(String addtime) {
		this.addtime = addtime;
	}

	public String getPaymenttime() {
		return paymenttime;
	}

	public void setPaymenttime(String paymenttime) {
		this.paymenttime = paymenttime;
	}

}

