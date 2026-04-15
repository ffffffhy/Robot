package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.CouponEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.CouponVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.CouponView;


/**
 * 优惠券
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
public interface CouponService extends IService<CouponEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CouponVO> selectListVO(QueryWrapper<CouponEntity> wrapper);
   	
   	CouponVO selectVO(@Param("ew") QueryWrapper<CouponEntity> wrapper);
   	
   	List<CouponView> selectListView(QueryWrapper<CouponEntity> wrapper);
   	
   	CouponView selectView(@Param("ew") QueryWrapper<CouponEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CouponEntity> wrapper);

   	

}

