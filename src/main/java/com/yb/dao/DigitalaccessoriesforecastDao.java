package com.yb.dao;

import com.yb.entity.DigitalaccessoriesforecastEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DigitalaccessoriesforecastVO;
import com.yb.entity.view.DigitalaccessoriesforecastView;


/**
 * 销量预测
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface DigitalaccessoriesforecastDao extends BaseMapper<DigitalaccessoriesforecastEntity> {
	
	List<DigitalaccessoriesforecastVO> selectListVO(@Param("ew") QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);
	
	DigitalaccessoriesforecastVO selectVO(@Param("ew") QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);
	
	List<DigitalaccessoriesforecastView> selectListView(@Param("ew") QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);

	List<DigitalaccessoriesforecastView> selectListView(Page page,@Param("ew") QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);

	
	DigitalaccessoriesforecastView selectView(@Param("ew") QueryWrapper<DigitalaccessoriesforecastEntity> wrapper);
	

}
