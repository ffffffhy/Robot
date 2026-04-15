package com.yb.dao;

import com.yb.entity.DiscusscuxiaohuodongEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscusscuxiaohuodongVO;
import com.yb.entity.view.DiscusscuxiaohuodongView;


/**
 * 促销活动评论
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
public interface DiscusscuxiaohuodongDao extends BaseMapper<DiscusscuxiaohuodongEntity> {
	
	List<DiscusscuxiaohuodongVO> selectListVO(@Param("ew") QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);
	
	DiscusscuxiaohuodongVO selectVO(@Param("ew") QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);
	
	List<DiscusscuxiaohuodongView> selectListView(@Param("ew") QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);

	List<DiscusscuxiaohuodongView> selectListView(Page page,@Param("ew") QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);

	
	DiscusscuxiaohuodongView selectView(@Param("ew") QueryWrapper<DiscusscuxiaohuodongEntity> wrapper);
	

}
