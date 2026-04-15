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
 * 订单
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
@TableName("orders")
@Data
public class OrdersEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public OrdersEntity() {
		
	}
	
	public OrdersEntity(T t) {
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
	private String orderid;
	
	/**
	 * 商品表名
	 */
	private String tablename;
	
	/**
	 * 用户id
	 */
	private Long userid;
	
	/**
	 * 商品id
	 */
	private Long goodid;
	
	/**
	 * 名称
	 */
	private String goodname;
	
	/**
	 * 图片
	 */
	private String picture;
	
	/**
	 * 购买数量
	 */
	private Integer buynumber;
	
	/**
	 * 价格
	 */
	private Double price;
	
	/**
	 * 总价格
	 */
	private Double total;
	
	/**
	 * 状态
	 */
	private String status;
	
	/**
	 * 支付类型
	 */
	private Integer type;
	
	/**
	 * 地址
	 */
	private String address;
	
	/**
	 * 电话
	 */
	private String tel;
	
	/**
	 * 收货人
	 */
	private String consignee;
	
	/**
	 * 物流
	 */
	private String logistics;
	
	/**
	 * 备注
	 */
	private String remark;
	
	/**
	 * 商户名称
	 */
	private String dianpumingcheng;
	
	/**
	 * 类型
	 */
	private String goodtype;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	/**
	 * 用户角色
	 */
	private String role;
	
	/**
	 * 券编号
	 */
	private String couponnumber;
	
	/**
	 * 优惠额
	 */
	private Double discountamount;
	
	/**
	 * 统一订单编号
	 */
	private String orderno;
	
	/**
	 * 退货原因
	 */
	private String returnreason;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
