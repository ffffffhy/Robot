package com.yb.dao;

import com.yb.entity.DiscussdigitalaccessoriesEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussdigitalaccessoriesVO;
import com.yb.entity.view.DiscussdigitalaccessoriesView;


/**
 * 数码配件
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
public interface DiscussdigitalaccessoriesDao extends BaseMapper<DiscussdigitalaccessoriesEntity> {
	
	List<DiscussdigitalaccessoriesVO> selectListVO(@Param("ew") QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);
	
	DiscussdigitalaccessoriesVO selectVO(@Param("ew") QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);
	
	List<DiscussdigitalaccessoriesView> selectListView(@Param("ew") QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);

	List<DiscussdigitalaccessoriesView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);

	
	DiscussdigitalaccessoriesView selectView(@Param("ew") QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper);
	

}
