package com.yb.dao;

import com.yb.entity.PeijianleixingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.PeijianleixingVO;
import com.yb.entity.view.PeijianleixingView;


/**
 * 配件类型
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface PeijianleixingDao extends BaseMapper<PeijianleixingEntity> {
	
	List<PeijianleixingVO> selectListVO(@Param("ew") QueryWrapper<PeijianleixingEntity> wrapper);
	
	PeijianleixingVO selectVO(@Param("ew") QueryWrapper<PeijianleixingEntity> wrapper);
	
	List<PeijianleixingView> selectListView(@Param("ew") QueryWrapper<PeijianleixingEntity> wrapper);

	List<PeijianleixingView> selectListView(Page page,@Param("ew") QueryWrapper<PeijianleixingEntity> wrapper);

	
	PeijianleixingView selectView(@Param("ew") QueryWrapper<PeijianleixingEntity> wrapper);
	

}
