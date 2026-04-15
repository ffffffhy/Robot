package com.yb.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import cn.hutool.core.annotation.Alias;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;


/**
 * 销量预测
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@TableName("digitalaccessoriesforecast")
@Data
public class DigitalaccessoriesforecastEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public DigitalaccessoriesforecastEntity() {
		
	}
	
	public DigitalaccessoriesforecastEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 配件名称
	 */
	private String accessoryname;
	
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
