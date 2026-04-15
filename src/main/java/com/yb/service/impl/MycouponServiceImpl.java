package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.MycouponDao;
import com.yb.entity.MycouponEntity;
import com.yb.service.MycouponService;
import com.yb.entity.vo.MycouponVO;
import com.yb.entity.view.MycouponView;

@Service("mycouponService")
public class MycouponServiceImpl extends ServiceImpl<MycouponDao, MycouponEntity> implements MycouponService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<MycouponEntity> page = baseMapper.selectPage(new Query<MycouponEntity>(params).getPage(),new QueryWrapper<MycouponEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<MycouponEntity> wrapper) {
        Page<MycouponEntity> page = baseMapper.selectPage(new Query<MycouponEntity>(params).getPage(),wrapper);
        Page<MycouponView> pageVo = (Page<MycouponView>)page.convert(MycouponView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<MycouponVO> selectListVO(QueryWrapper<MycouponEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public MycouponVO selectVO(QueryWrapper<MycouponEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<MycouponView> selectListView(QueryWrapper<MycouponEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public MycouponView selectView(QueryWrapper<MycouponEntity> wrapper) {
        MycouponEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new MycouponView(entity);
        } else {
            return null;
        }
	}


}
