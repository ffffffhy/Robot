package com.yb.dao;

import com.yb.entity.ShouhoushenqingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ShouhoushenqingVO;
import com.yb.entity.view.ShouhoushenqingView;


/**
 * 售后申请
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface ShouhoushenqingDao extends BaseMapper<ShouhoushenqingEntity> {
	
	List<ShouhoushenqingVO> selectListVO(@Param("ew") QueryWrapper<ShouhoushenqingEntity> wrapper);
	
	ShouhoushenqingVO selectVO(@Param("ew") QueryWrapper<ShouhoushenqingEntity> wrapper);
	
	List<ShouhoushenqingView> selectListView(@Param("ew") QueryWrapper<ShouhoushenqingEntity> wrapper);

	List<ShouhoushenqingView> selectListView(Page page,@Param("ew") QueryWrapper<ShouhoushenqingEntity> wrapper);

	
	ShouhoushenqingView selectView(@Param("ew") QueryWrapper<ShouhoushenqingEntity> wrapper);
	

}
