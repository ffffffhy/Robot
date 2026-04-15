package com.yb.dao;

import com.yb.entity.DiscussnewsEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussnewsVO;
import com.yb.entity.view.DiscussnewsView;


/**
 * 消息通知
 * 
 * @author 
 * @email 
 * @date 2026-03-08 21:41:42
 */
public interface DiscussnewsDao extends BaseMapper<DiscussnewsEntity> {
	
	List<DiscussnewsVO> selectListVO(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
	
	DiscussnewsVO selectVO(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
	
	List<DiscussnewsView> selectListView(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);

	List<DiscussnewsView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);

	
	DiscussnewsView selectView(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
	

}
