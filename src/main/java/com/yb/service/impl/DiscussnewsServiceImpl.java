package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussnewsDao;
import com.yb.entity.DiscussnewsEntity;
import com.yb.service.DiscussnewsService;
import com.yb.entity.vo.DiscussnewsVO;
import com.yb.entity.view.DiscussnewsView;

@Service("discussnewsService")
public class DiscussnewsServiceImpl extends ServiceImpl<DiscussnewsDao, DiscussnewsEntity> implements DiscussnewsService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussnewsEntity> page = baseMapper.selectPage(new Query<DiscussnewsEntity>(params).getPage(),new QueryWrapper<DiscussnewsEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussnewsEntity> wrapper) {
        Page<DiscussnewsEntity> page = baseMapper.selectPage(new Query<DiscussnewsEntity>(params).getPage(),wrapper);
        Page<DiscussnewsView> pageVo = (Page<DiscussnewsView>)page.convert(DiscussnewsView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussnewsVO> selectListVO(QueryWrapper<DiscussnewsEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussnewsVO selectVO(QueryWrapper<DiscussnewsEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussnewsView> selectListView(QueryWrapper<DiscussnewsEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussnewsView selectView(QueryWrapper<DiscussnewsEntity> wrapper) {
        DiscussnewsEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussnewsView(entity);
        } else {
            return null;
        }
	}


}
