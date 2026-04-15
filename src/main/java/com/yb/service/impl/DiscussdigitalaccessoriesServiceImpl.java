package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussdigitalaccessoriesDao;
import com.yb.entity.DiscussdigitalaccessoriesEntity;
import com.yb.service.DiscussdigitalaccessoriesService;
import com.yb.entity.vo.DiscussdigitalaccessoriesVO;
import com.yb.entity.view.DiscussdigitalaccessoriesView;

@Service("discussdigitalaccessoriesService")
public class DiscussdigitalaccessoriesServiceImpl extends ServiceImpl<DiscussdigitalaccessoriesDao, DiscussdigitalaccessoriesEntity> implements DiscussdigitalaccessoriesService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussdigitalaccessoriesEntity> page = baseMapper.selectPage(new Query<DiscussdigitalaccessoriesEntity>(params).getPage(),new QueryWrapper<DiscussdigitalaccessoriesEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper) {
        Page<DiscussdigitalaccessoriesEntity> page = baseMapper.selectPage(new Query<DiscussdigitalaccessoriesEntity>(params).getPage(),wrapper);
        Page<DiscussdigitalaccessoriesView> pageVo = (Page<DiscussdigitalaccessoriesView>)page.convert(DiscussdigitalaccessoriesView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussdigitalaccessoriesVO> selectListVO(QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussdigitalaccessoriesVO selectVO(QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussdigitalaccessoriesView> selectListView(QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussdigitalaccessoriesView selectView(QueryWrapper<DiscussdigitalaccessoriesEntity> wrapper) {
        DiscussdigitalaccessoriesEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussdigitalaccessoriesView(entity);
        } else {
            return null;
        }
	}


}
