package com.yb.entity.model;

import com.yb.entity.TixianjiluEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 提现记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public class TixianjiluModel  implements Serializable {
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
	 * 提现时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date tixianshijian;
		
	/**
	 * 跨表用户id
	 */
	
	private Long crossuserid;
		
	/**
	 * 跨表主键id
	 */
	
	private Long crossrefid;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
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
	 * 设置：提现时间
	 */
	 
	public void setTixianshijian(Date tixianshijian) {
		this.tixianshijian = tixianshijian;
	}
	
	/**
	 * 获取：提现时间
	 */
	public Date getTixianshijian() {
		return tixianshijian;
	}
				
	
	/**
	 * 设置：跨表用户id
	 */
	 
	public void setCrossuserid(Long crossuserid) {
		this.crossuserid = crossuserid;
	}
	
	/**
	 * 获取：跨表用户id
	 */
	public Long getCrossuserid() {
		return crossuserid;
	}
				
	
	/**
	 * 设置：跨表主键id
	 */
	 
	public void setCrossrefid(Long crossrefid) {
		this.crossrefid = crossrefid;
	}
	
	/**
	 * 获取：跨表主键id
	 */
	public Long getCrossrefid() {
		return crossrefid;
	}
				
	
	/**
	 * 设置：是否审核
	 */
	 
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
				
	
	/**
	 * 设置：审核回复
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
			
}
