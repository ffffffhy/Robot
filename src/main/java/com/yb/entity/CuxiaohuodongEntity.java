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
 * 促销活动
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@TableName("cuxiaohuodong")
@Data
public class CuxiaohuodongEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public CuxiaohuodongEntity() {
		
	}
	
	public CuxiaohuodongEntity(T t) {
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
	 * 配件类型
	 */
	private String accessorytype;
	
	/**
	 * 品牌
	 */
	private String brand;
	
	/**
	 * 型号
	 */
	private String model;
	
	/**
	 * 材质
	 */
	private String material;
	
	/**
	 * 销量
	 */
	private Integer sales;
	
	/**
	 * 配件描述
	 */
	private String accessorydescription;
	
	/**
	 * 配件图片
	 */
	private String peijiantupian;
	
	/**
	 * 店铺名称
	 */
	private String dianpumingcheng;
	
	/**
	 * 单限
	 */
	private Integer onelimittimes;
	
	/**
	 * 库存
	 */
	private Integer alllimittimes;
	
	/**
	 * 价格
	 */
	private Double price;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	/**
	 * 赞
	 */
	private Integer thumbsupnum;
	
	/**
	 * 踩
	 */
	private Integer crazilynum;
	
	/**
	 * 最近点击时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date clicktime;
	
	/**
	 * 倒计结束时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date reversetime;
	
	/**
	 * 点击次数
	 */
	private Integer clicknum;
	
	/**
	 * 评论数
	 */
	private Integer discussnum;
	
	/**
	 * 评分
	 */
	private Double totalscore;
	
	/**
	 * 是否上架(1:上架，0:下架)
	 */
	private Integer onshelves;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
