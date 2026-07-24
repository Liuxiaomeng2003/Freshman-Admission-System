package com.service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.PaymentinfoMapper;
import com.model.Paymentinfo;
import com.util.PageBean;
@Service
public class PaymentinfoServiceImpl implements PaymentinfoService{
        
	@Autowired
	private PaymentinfoMapper paymentinfoMapper;

	//查询多条记录
	public List<Paymentinfo> queryPaymentinfoList(Paymentinfo paymentinfo,PageBean page) throws Exception {
		Map<String, Object> map =getQueryMap(paymentinfo, page);
		
		List<Paymentinfo> getPaymentinfo = paymentinfoMapper.query(map);
		
		return getPaymentinfo;
	}
	
	//得到记录总数
	@Override
	public int getCount(Paymentinfo paymentinfo) {
		Map<String, Object> map = getQueryMap(paymentinfo, null);
		int count = paymentinfoMapper.getCount(map);
		return count;
	}
	
	private Map<String, Object> getQueryMap(Paymentinfo paymentinfo,PageBean page){
		Map<String, Object> map = new HashMap<String, Object>();
		if(paymentinfo!=null){
			map.put("id", paymentinfo.getId());
			map.put("uno", paymentinfo.getUno());
			map.put("tuition", paymentinfo.getTuition());
			map.put("dormitoryfee", paymentinfo.getDormitoryfee());
			map.put("totalamount", paymentinfo.getTotalamount());
			map.put("paymentstatus", paymentinfo.getPaymentstatus());
			map.put("addtime", paymentinfo.getAddtime());
			map.put("paymenttime", paymentinfo.getPaymenttime());
			map.put("sort", paymentinfo.getSort());
			map.put("condition", paymentinfo.getCondition());

		}
		PageBean.setPageMap(map, page);
		return map;
	}
		
	//添加
	public int insertPaymentinfo(Paymentinfo paymentinfo) throws Exception {
		return paymentinfoMapper.insertPaymentinfo(paymentinfo);
	}

	//根据ID删除
	public int deletePaymentinfo(int id) throws Exception {
		return paymentinfoMapper.deletePaymentinfo(id);
	}

	//更新
	public int updatePaymentinfo(Paymentinfo paymentinfo) throws Exception {
		return paymentinfoMapper.updatePaymentinfo(paymentinfo);
	}
	
	//根据ID得到对应的记录
	public Paymentinfo queryPaymentinfoById(int id) throws Exception {
		Paymentinfo po =  paymentinfoMapper.queryPaymentinfoById(id);
		return po;
	}
}

