package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscusscuxiaohuodongEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscusscuxiaohuodongVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscusscuxiaohuodongView;


/**
 * 促销活动评论
 *
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
public interface DiscusscuxiaohuodongService extends IService<DiscusscuxiaohuodongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusscuxiaohuodongVO> selectListVO(QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);
   	
   	DiscusscuxiaohuodongVO selectVO(@Param("ew") QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);
   	
   	List<DiscusscuxiaohuodongView> selectListView(QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);
   	
   	DiscusscuxiaohuodongView selectView(@Param("ew") QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);

   	

}

