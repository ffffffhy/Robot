package com.yb.dao;

import com.yb.entity.CuxiaohuodongEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.CuxiaohuodongVO;
import com.yb.entity.view.CuxiaohuodongView;


/**
 * 促销活动
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface CuxiaohuodongDao extends BaseMapper<CuxiaohuodongEntity> {
	
	List<CuxiaohuodongVO> selectListVO(@Param("ew") QueryWrapper<CuxiaohuodongEntity> wrapper);
	
	CuxiaohuodongVO selectVO(@Param("ew") QueryWrapper<CuxiaohuodongEntity> wrapper);
	
	List<CuxiaohuodongView> selectListView(@Param("ew") QueryWrapper<CuxiaohuodongEntity> wrapper);

	List<CuxiaohuodongView> selectListView(Page page,@Param("ew") QueryWrapper<CuxiaohuodongEntity> wrapper);

	
	CuxiaohuodongView selectView(@Param("ew") QueryWrapper<CuxiaohuodongEntity> wrapper);
	

}
