package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.MycouponEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.MycouponVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.MycouponView;


/**
 * 我的优惠券
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
public interface MycouponService extends IService<MycouponEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MycouponVO> selectListVO(QueryWrapper<MycouponEntity> wrapper);
   	
   	MycouponVO selectVO(@Param("ew") QueryWrapper<MycouponEntity> wrapper);
   	
   	List<MycouponView> selectListView(QueryWrapper<MycouponEntity> wrapper);
   	
   	MycouponView selectView(@Param("ew") QueryWrapper<MycouponEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<MycouponEntity> wrapper);

   	

}

