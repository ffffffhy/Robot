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
 * 待提现佣金
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@TableName("daitixianyongjin")
@Data
public class DaitixianyongjinEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public DaitixianyongjinEntity() {
		
	}
	
	public DaitixianyongjinEntity(T t) {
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
	 * 订单编号
	 */
	private String dingdanbianhao;
	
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
