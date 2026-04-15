package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.PeijianleixingDao;
import com.yb.entity.PeijianleixingEntity;
import com.yb.service.PeijianleixingService;
import com.yb.entity.vo.PeijianleixingVO;
import com.yb.entity.view.PeijianleixingView;

@Service("peijianleixingService")
public class PeijianleixingServiceImpl extends ServiceImpl<PeijianleixingDao, PeijianleixingEntity> implements PeijianleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PeijianleixingEntity> page = baseMapper.selectPage(new Query<PeijianleixingEntity>(params).getPage(),new QueryWrapper<PeijianleixingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<PeijianleixingEntity> wrapper) {
        Page<PeijianleixingEntity> page = baseMapper.selectPage(new Query<PeijianleixingEntity>(params).getPage(),wrapper);
        Page<PeijianleixingView> pageVo = (Page<PeijianleixingView>)page.convert(PeijianleixingView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<PeijianleixingVO> selectListVO(QueryWrapper<PeijianleixingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PeijianleixingVO selectVO(QueryWrapper<PeijianleixingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PeijianleixingView> selectListView(QueryWrapper<PeijianleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PeijianleixingView selectView(QueryWrapper<PeijianleixingEntity> wrapper) {
        PeijianleixingEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new PeijianleixingView(entity);
        } else {
            return null;
        }
	}


}
