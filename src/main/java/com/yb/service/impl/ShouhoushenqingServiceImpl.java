package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ShouhoushenqingDao;
import com.yb.entity.ShouhoushenqingEntity;
import com.yb.service.ShouhoushenqingService;
import com.yb.entity.vo.ShouhoushenqingVO;
import com.yb.entity.view.ShouhoushenqingView;

@Service("shouhoushenqingService")
public class ShouhoushenqingServiceImpl extends ServiceImpl<ShouhoushenqingDao, ShouhoushenqingEntity> implements ShouhoushenqingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShouhoushenqingEntity> page = baseMapper.selectPage(new Query<ShouhoushenqingEntity>(params).getPage(),new QueryWrapper<ShouhoushenqingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ShouhoushenqingEntity> wrapper) {
        Page<ShouhoushenqingEntity> page = baseMapper.selectPage(new Query<ShouhoushenqingEntity>(params).getPage(),wrapper);
        Page<ShouhoushenqingView> pageVo = (Page<ShouhoushenqingView>)page.convert(ShouhoushenqingView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ShouhoushenqingVO> selectListVO(QueryWrapper<ShouhoushenqingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShouhoushenqingVO selectVO(QueryWrapper<ShouhoushenqingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShouhoushenqingView> selectListView(QueryWrapper<ShouhoushenqingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShouhoushenqingView selectView(QueryWrapper<ShouhoushenqingEntity> wrapper) {
        ShouhoushenqingEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ShouhoushenqingView(entity);
        } else {
            return null;
        }
	}


}
