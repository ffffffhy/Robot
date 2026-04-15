package com.yb.entity.model;

import com.yb.entity.DigitalaccessoriesforecastEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 销量预测
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public class DigitalaccessoriesforecastModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 品牌
	 */
	
	private String brand;
		
	/**
	 * 价格
	 */
	
	private Double price;
		
	/**
	 * 销量
	 */
	
	private Integer sales;
		
	/**
	 * 用户id
	 */
	
	private Long userid;
				
	
	/**
	 * 设置：品牌
	 */
	 
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	/**
	 * 获取：品牌
	 */
	public String getBrand() {
		return brand;
	}
				
	
	/**
	 * 设置：价格
	 */
	 
	public void setPrice(Double price) {
		this.price = price;
	}
	
	/**
	 * 获取：价格
	 */
	public Double getPrice() {
		return price;
	}
				
	
	/**
	 * 设置：销量
	 */
	 
	public void setSales(Integer sales) {
		this.sales = sales;
	}
	
	/**
	 * 获取：销量
	 */
	public Integer getSales() {
		return sales;
	}
				
	
	/**
	 * 设置：用户id
	 */
	 
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	/**
	 * 获取：用户id
	 */
	public Long getUserid() {
		return userid;
	}
			
}
