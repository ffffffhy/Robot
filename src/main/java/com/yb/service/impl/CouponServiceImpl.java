package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.CouponDao;
import com.yb.entity.CouponEntity;
import com.yb.service.CouponService;
import com.yb.entity.vo.CouponVO;
import com.yb.entity.view.CouponView;

@Service("couponService")
public class CouponServiceImpl extends ServiceImpl<CouponDao, CouponEntity> implements CouponService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CouponEntity> page = baseMapper.selectPage(new Query<CouponEntity>(params).getPage(),new QueryWrapper<CouponEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CouponEntity> wrapper) {
        Page<CouponEntity> page = baseMapper.selectPage(new Query<CouponEntity>(params).getPage(),wrapper);
        Page<CouponView> pageVo = (Page<CouponView>)page.convert(CouponView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<CouponVO> selectListVO(QueryWrapper<CouponEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CouponVO selectVO(QueryWrapper<CouponEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CouponView> selectListView(QueryWrapper<CouponEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CouponView selectView(QueryWrapper<CouponEntity> wrapper) {
        CouponEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new CouponView(entity);
        } else {
            return null;
        }
	}


}
