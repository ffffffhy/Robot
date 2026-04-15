package com.yb.dao;

import com.yb.entity.MycouponEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.MycouponVO;
import com.yb.entity.view.MycouponView;


/**
 * 我的优惠券
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
public interface MycouponDao extends BaseMapper<MycouponEntity> {
	
	List<MycouponVO> selectListVO(@Param("ew") QueryWrapper<MycouponEntity> wrapper);
	
	MycouponVO selectVO(@Param("ew") QueryWrapper<MycouponEntity> wrapper);
	
	List<MycouponView> selectListView(@Param("ew") QueryWrapper<MycouponEntity> wrapper);

	List<MycouponView> selectListView(Page page,@Param("ew") QueryWrapper<MycouponEntity> wrapper);

	
	MycouponView selectView(@Param("ew") QueryWrapper<MycouponEntity> wrapper);
	

}
