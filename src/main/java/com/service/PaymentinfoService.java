package com.service;
import java.util.List;

import com.model.Paymentinfo;
import com.util.PageBean;

public interface PaymentinfoService{
	
	//查询多条记录
	public List<Paymentinfo> queryPaymentinfoList(Paymentinfo paymentinfo,PageBean page) throws Exception;
 
	//添加
	public int insertPaymentinfo(Paymentinfo paymentinfo) throws Exception ;
	
	//根据ID删除
	public int deletePaymentinfo(int id) throws Exception ;
	
	//更新
	public int updatePaymentinfo(Paymentinfo paymentinfo) throws Exception ;
	
	//根据ID查询单条数据
	public Paymentinfo queryPaymentinfoById(int id) throws Exception ;
	
	//得到记录总数
	int getCount(Paymentinfo paymentinfo);

}

