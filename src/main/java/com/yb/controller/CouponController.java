package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;

import com.yb.entity.CouponEntity;
import com.yb.entity.view.CouponView;

import com.yb.service.CouponService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 优惠券
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
@RestController
@RequestMapping("/coupon")
public class CouponController {
    @Autowired
    private CouponService couponService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CouponEntity coupon,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date startimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date startimeend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date endtimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date endtimeend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			coupon.setDianpumingcheng((String)request.getSession().getAttribute("username"));
		}
		else {
            if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
                coupon.setUserid((Long)request.getSession().getAttribute("userId"));
            }
        }
        //设置查询条件
        QueryWrapper<CouponEntity> ew = new QueryWrapper<CouponEntity>();
        if(startimestart!=null) ew.ge("startime", startimestart);
        if(startimeend!=null) ew.le("startime", startimeend);
        if(endtimestart!=null) ew.ge("endtime", endtimestart);
        if(endtimeend!=null) ew.le("endtime", endtimeend);


        //查询结果
		PageUtils page = couponService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, coupon), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CouponEntity coupon,
                @RequestParam(required = false) Double fullamountstart,
                @RequestParam(required = false) Double fullamountend,
                @RequestParam(required = false) Double discountamountstart,
                @RequestParam(required = false) Double discountamountend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date startimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date startimeend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date endtimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date endtimeend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			coupon.setDianpumingcheng((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<CouponEntity> ew = new QueryWrapper<CouponEntity>();
        if(fullamountstart!=null) ew.ge("fullamount", fullamountstart);
        if(fullamountend!=null) ew.le("fullamount", fullamountend);
        if(discountamountstart!=null) ew.ge("discountamount", discountamountstart);
        if(discountamountend!=null) ew.le("discountamount", discountamountend);
        if(startimestart!=null) ew.ge("startime", startimestart);
        if(startimeend!=null) ew.le("startime", startimeend);
        if(endtimestart!=null) ew.ge("endtime", endtimestart);
        if(endtimeend!=null) ew.le("endtime", endtimeend);

        //查询结果
		PageUtils page = couponService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, coupon), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CouponEntity coupon){
       	QueryWrapper<CouponEntity> ew = new QueryWrapper<CouponEntity>();
      	ew.allEq(MPUtil.allEQMapPre( coupon, "coupon"));
        return R.ok().put("data", couponService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CouponEntity coupon){
        QueryWrapper< CouponEntity> ew = new QueryWrapper< CouponEntity>();
 		ew.allEq(MPUtil.allEQMapPre( coupon, "coupon"));
		CouponView couponView =  couponService.selectView(ew);
		return R.ok("查询优惠券成功").put("data", couponView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CouponEntity coupon = couponService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(coupon,deSens);
        return R.ok().put("data", coupon);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CouponEntity coupon = couponService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(coupon,deSens);
        return R.ok().put("data", coupon);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CouponEntity coupon, HttpServletRequest request){
        //ValidatorUtils.validateEntity(coupon);
        if(coupon.getUserid()==null){
            coupon.setUserid((Long) request.getSession().getAttribute("userId"));
        }
        couponService.save(coupon);
        return R.ok().put("data",coupon.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CouponEntity coupon, HttpServletRequest request){
        //ValidatorUtils.validateEntity(coupon);
    	coupon.setUserid((Long)request.getSession().getAttribute("userId"));
        couponService.save(coupon);
        return R.ok().put("data",coupon.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        CouponEntity coupon = couponService.getOne(new QueryWrapper<CouponEntity>().eq("", username));
        return R.ok().put("data", coupon);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody CouponEntity coupon, HttpServletRequest request){
        //ValidatorUtils.validateEntity(coupon);
        //全部更新
        couponService.updateById(coupon);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        couponService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,CouponEntity coupon, HttpServletRequest request,String pre){
        QueryWrapper<CouponEntity> ew = new QueryWrapper<CouponEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = couponService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, coupon), params), params));
        return R.ok().put("data", page);
    }




    // hasAlipay:$hasAlipay




}
