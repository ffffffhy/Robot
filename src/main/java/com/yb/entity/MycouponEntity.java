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
 * 我的优惠券
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
@TableName("mycoupon")
@Data
public class MycouponEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public MycouponEntity() {
		
	}
	
	public MycouponEntity(T t) {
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
	 * 用户id
	 */
	private Long userid;
	
	/**
	 * 优惠券id
	 */
	private Long couponid;
	
	/**
	 * 名称
	 */
	private String name;
	
	/**
	 * 券编号
	 */
	private String couponnumber;
	
	/**
	 * 表名
	 */
	private String tablename;
	
	/**
	 * 满额
	 */
	private Double fullamount;
	
	/**
	 * 优惠额
	 */
	private Double discountamount;
	
	/**
	 * 生效时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date startime;
	
	/**
	 * 过期时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date endtime;
	
	/**
	 * 优惠券类型
	 */
	private String type;
	
	/**
	 * 备注
	 */
	private String remark;
	
	/**
	 * 状态
	 */
	private String status;
	
	/**
	 * 商户名称
	 */
	private String dianpumingcheng;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
