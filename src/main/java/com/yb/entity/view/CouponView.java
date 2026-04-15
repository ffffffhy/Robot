package com.yb.entity.view;

import com.yb.entity.CouponEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 优惠券
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
@TableName("coupon")
public class CouponView  extends CouponEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CouponView(){
	}
 
 	public CouponView(CouponEntity couponEntity){
 	try {
			BeanUtils.copyProperties(couponEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
