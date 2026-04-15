package com.yb.entity.view;

import com.yb.entity.CuxiaohuodongEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 促销活动
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@TableName("cuxiaohuodong")
public class CuxiaohuodongView  extends CuxiaohuodongEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CuxiaohuodongView(){
	}
 
 	public CuxiaohuodongView(CuxiaohuodongEntity cuxiaohuodongEntity){
 	try {
			BeanUtils.copyProperties(cuxiaohuodongEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
