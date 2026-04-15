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

import com.yb.entity.MycouponEntity;
import com.yb.entity.view.MycouponView;

import com.yb.service.MycouponService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 我的优惠券
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:41
 */
@RestController
@RequestMapping("/mycoupon")
public class MycouponController {
    @Autowired
    private MycouponService mycouponService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MycouponEntity mycoupon,
		HttpServletRequest request){
        if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
            mycoupon.setUserid((Long)request.getSession().getAttribute("userId"));
        }
        //设置查询条件
        QueryWrapper<MycouponEntity> ew = new QueryWrapper<MycouponEntity>();


        //查询结果
		PageUtils page = mycouponService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, mycoupon), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,MycouponEntity mycoupon,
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
			mycoupon.setDianpumingcheng((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<MycouponEntity> ew = new QueryWrapper<MycouponEntity>();
        if(fullamountstart!=null) ew.ge("fullamount", fullamountstart);
        if(fullamountend!=null) ew.le("fullamount", fullamountend);
        if(discountamountstart!=null) ew.ge("discountamount", discountamountstart);
        if(discountamountend!=null) ew.le("discountamount", discountamountend);
        if(startimestart!=null) ew.ge("startime", startimestart);
        if(startimeend!=null) ew.le("startime", startimeend);
        if(endtimestart!=null) ew.ge("endtime", endtimestart);
        if(endtimeend!=null) ew.le("endtime", endtimeend);

        //查询结果
		PageUtils page = mycouponService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, mycoupon), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MycouponEntity mycoupon){
       	QueryWrapper<MycouponEntity> ew = new QueryWrapper<MycouponEntity>();
      	ew.allEq(MPUtil.allEQMapPre( mycoupon, "mycoupon"));
        return R.ok().put("data", mycouponService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MycouponEntity mycoupon){
        QueryWrapper< MycouponEntity> ew = new QueryWrapper< MycouponEntity>();
 		ew.allEq(MPUtil.allEQMapPre( mycoupon, "mycoupon"));
		MycouponView mycouponView =  mycouponService.selectView(ew);
		return R.ok("查询我的优惠券成功").put("data", mycouponView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MycouponEntity mycoupon = mycouponService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(mycoupon,deSens);
        return R.ok().put("data", mycoupon);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MycouponEntity mycoupon = mycouponService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(mycoupon,deSens);
        return R.ok().put("data", mycoupon);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MycouponEntity mycoupon, HttpServletRequest request){
        //ValidatorUtils.validateEntity(mycoupon);
        if(mycoupon.getUserid()==null){
            mycoupon.setUserid((Long) request.getSession().getAttribute("userId"));
        }
        mycouponService.save(mycoupon);
        return R.ok().put("data",mycoupon.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody MycouponEntity mycoupon, HttpServletRequest request){
        //ValidatorUtils.validateEntity(mycoupon);
    	mycoupon.setUserid((Long)request.getSession().getAttribute("userId"));
        mycouponService.save(mycoupon);
        return R.ok().put("data",mycoupon.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        MycouponEntity mycoupon = mycouponService.getOne(new QueryWrapper<MycouponEntity>().eq("", username));
        return R.ok().put("data", mycoupon);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody MycouponEntity mycoupon, HttpServletRequest request){
        //ValidatorUtils.validateEntity(mycoupon);
        //全部更新
        mycouponService.updateById(mycoupon);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        mycouponService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,MycouponEntity mycoupon, HttpServletRequest request,String pre){
        QueryWrapper<MycouponEntity> ew = new QueryWrapper<MycouponEntity>();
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

		PageUtils page = mycouponService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, mycoupon), params), params));
        return R.ok().put("data", page);
    }




    // hasAlipay:$hasAlipay




}
