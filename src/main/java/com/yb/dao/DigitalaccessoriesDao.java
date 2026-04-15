package com.yb.dao;

import com.yb.entity.DigitalaccessoriesEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DigitalaccessoriesVO;
import com.yb.entity.view.DigitalaccessoriesView;


/**
 * 数码配件
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface DigitalaccessoriesDao extends BaseMapper<DigitalaccessoriesEntity> {
	
	List<DigitalaccessoriesVO> selectListVO(@Param("ew") QueryWrapper<DigitalaccessoriesEntity> wrapper);
	
	DigitalaccessoriesVO selectVO(@Param("ew") QueryWrapper<DigitalaccessoriesEntity> wrapper);
	
	List<DigitalaccessoriesView> selectListView(@Param("ew") QueryWrapper<DigitalaccessoriesEntity> wrapper);

	List<DigitalaccessoriesView> selectListView(Page page,@Param("ew") QueryWrapper<DigitalaccessoriesEntity> wrapper);

	
	DigitalaccessoriesView selectView(@Param("ew") QueryWrapper<DigitalaccessoriesEntity> wrapper);
	

}
