package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ShouhoushenqingEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ShouhoushenqingVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ShouhoushenqingView;


/**
 * 售后申请
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface ShouhoushenqingService extends IService<ShouhoushenqingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShouhoushenqingVO> selectListVO(QueryWrapper<ShouhoushenqingEntity> wrapper);
   	
   	ShouhoushenqingVO selectVO(@Param("ew") QueryWrapper<ShouhoushenqingEntity> wrapper);
   	
   	List<ShouhoushenqingView> selectListView(QueryWrapper<ShouhoushenqingEntity> wrapper);
   	
   	ShouhoushenqingView selectView(@Param("ew") QueryWrapper<ShouhoushenqingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ShouhoushenqingEntity> wrapper);

   	

}

