package com.yb.dao;

import com.yb.entity.DaitixianyongjinEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DaitixianyongjinVO;
import com.yb.entity.view.DaitixianyongjinView;


/**
 * 待提现佣金
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
public interface DaitixianyongjinDao extends BaseMapper<DaitixianyongjinEntity> {
	
	List<DaitixianyongjinVO> selectListVO(@Param("ew") QueryWrapper<DaitixianyongjinEntity> wrapper);
	
	DaitixianyongjinVO selectVO(@Param("ew") QueryWrapper<DaitixianyongjinEntity> wrapper);
	
	List<DaitixianyongjinView> selectListView(@Param("ew") QueryWrapper<DaitixianyongjinEntity> wrapper);

	List<DaitixianyongjinView> selectListView(Page page,@Param("ew") QueryWrapper<DaitixianyongjinEntity> wrapper);

	
	DaitixianyongjinView selectView(@Param("ew") QueryWrapper<DaitixianyongjinEntity> wrapper);
	

}
