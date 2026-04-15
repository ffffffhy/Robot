package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.CuxiaohuodongEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.CuxiaohuodongVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.CuxiaohuodongView;


/**
 * 促销活动
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface CuxiaohuodongService extends IService<CuxiaohuodongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CuxiaohuodongVO> selectListVO(QueryWrapper<CuxiaohuodongEntity> wrapper);
   	
   	CuxiaohuodongVO selectVO(@Param("ew") QueryWrapper<CuxiaohuodongEntity> wrapper);
   	
   	List<CuxiaohuodongView> selectListView(QueryWrapper<CuxiaohuodongEntity> wrapper);
   	
   	CuxiaohuodongView selectView(@Param("ew") QueryWrapper<CuxiaohuodongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CuxiaohuodongEntity> wrapper);

   	

}

