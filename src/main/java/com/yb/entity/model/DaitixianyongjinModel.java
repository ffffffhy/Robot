package com.yb.entity.model;

import com.yb.entity.DaitixianyongjinEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 待提现佣金
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public class DaitixianyongjinModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 店铺名称
	 */
	
	private String dianpumingcheng;
		
	/**
	 * 收益金额
	 */
	
	private Double shouyijine;
		
	/**
	 * 平台抽成
	 */
	
	private Double pingtaichoucheng;
		
	/**
	 * 佣金金额
	 */
	
	private Double yongjinjine;
		
	/**
	 * 创建时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date chuangjianshijian;
				
	
	/**
	 * 设置：店铺名称
	 */
	 
	public void setDianpumingcheng(String dianpumingcheng) {
		this.dianpumingcheng = dianpumingcheng;
	}
	
	/**
	 * 获取：店铺名称
	 */
	public String getDianpumingcheng() {
		return dianpumingcheng;
	}
				
	
	/**
	 * 设置：收益金额
	 */
	 
	public void setShouyijine(Double shouyijine) {
		this.shouyijine = shouyijine;
	}
	
	/**
	 * 获取：收益金额
	 */
	public Double getShouyijine() {
		return shouyijine;
	}
				
	
	/**
	 * 设置：平台抽成
	 */
	 
	public void setPingtaichoucheng(Double pingtaichoucheng) {
		this.pingtaichoucheng = pingtaichoucheng;
	}
	
	/**
	 * 获取：平台抽成
	 */
	public Double getPingtaichoucheng() {
		return pingtaichoucheng;
	}
				
	
	/**
	 * 设置：佣金金额
	 */
	 
	public void setYongjinjine(Double yongjinjine) {
		this.yongjinjine = yongjinjine;
	}
	
	/**
	 * 获取：佣金金额
	 */
	public Double getYongjinjine() {
		return yongjinjine;
	}
				
	
	/**
	 * 设置：创建时间
	 */
	 
	public void setChuangjianshijian(Date chuangjianshijian) {
		this.chuangjianshijian = chuangjianshijian;
	}
	
	/**
	 * 获取：创建时间
	 */
	public Date getChuangjianshijian() {
		return chuangjianshijian;
	}
			
}
