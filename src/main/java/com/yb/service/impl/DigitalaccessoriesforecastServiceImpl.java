package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DigitalaccessoriesforecastDao;
import com.yb.entity.DigitalaccessoriesforecastEntity;
import com.yb.service.DigitalaccessoriesforecastService;
import com.yb.entity.vo.DigitalaccessoriesforecastVO;
import com.yb.entity.view.DigitalaccessoriesforecastView;

@Service("digitalaccessoriesforecastService")
public class DigitalaccessoriesforecastServiceImpl extends ServiceImpl<DigitalaccessoriesforecastDao, DigitalaccessoriesforecastEntity> implements DigitalaccessoriesforecastService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DigitalaccessoriesforecastEntity> page = baseMapper.selectPage(new Query<DigitalaccessoriesforecastEntity>(params).getPage(),new QueryWrapper<DigitalaccessoriesforecastEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DigitalaccessoriesforecastEntity> wrapper) {
        Page<DigitalaccessoriesforecastEntity> page = baseMapper.selectPage(new Query<DigitalaccessoriesforecastEntity>(params).getPage(),wrapper);
        Page<DigitalaccessoriesforecastView> pageVo = (Page<DigitalaccessoriesforecastView>)page.convert(DigitalaccessoriesforecastView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DigitalaccessoriesforecastVO> selectListVO(QueryWrapper<DigitalaccessoriesforecastEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DigitalaccessoriesforecastVO selectVO(QueryWrapper<DigitalaccessoriesforecastEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DigitalaccessoriesforecastView> selectListView(QueryWrapper<DigitalaccessoriesforecastEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DigitalaccessoriesforecastView selectView(QueryWrapper<DigitalaccessoriesforecastEntity> wrapper) {
        DigitalaccessoriesforecastEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DigitalaccessoriesforecastView(entity);
        } else {
            return null;
        }
	}


}
