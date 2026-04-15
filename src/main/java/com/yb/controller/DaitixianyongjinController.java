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

import com.yb.entity.DaitixianyongjinEntity;
import com.yb.entity.view.DaitixianyongjinView;

import com.yb.service.DaitixianyongjinService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 待提现佣金
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@RestController
@RequestMapping("/daitixianyongjin")
public class DaitixianyongjinController {
    @Autowired
    private DaitixianyongjinService daitixianyongjinService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DaitixianyongjinEntity daitixianyongjin,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chuangjianshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chuangjianshijianend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			daitixianyongjin.setDianpumingcheng((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<DaitixianyongjinEntity> ew = new QueryWrapper<DaitixianyongjinEntity>();
        if(chuangjianshijianstart!=null) ew.ge("chuangjianshijian", chuangjianshijianstart);
        if(chuangjianshijianend!=null) ew.le("chuangjianshijian", chuangjianshijianend);


        //查询结果
		PageUtils page = daitixianyongjinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, daitixianyongjin), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DaitixianyongjinEntity daitixianyongjin,
                @RequestParam(required = false) Double shouyijinestart,
                @RequestParam(required = false) Double shouyijineend,
                @RequestParam(required = false) Double pingtaichouchengstart,
                @RequestParam(required = false) Double pingtaichouchengend,
                @RequestParam(required = false) Double yongjinjinestart,
                @RequestParam(required = false) Double yongjinjineend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chuangjianshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chuangjianshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DaitixianyongjinEntity> ew = new QueryWrapper<DaitixianyongjinEntity>();
        if(shouyijinestart!=null) ew.ge("shouyijine", shouyijinestart);
        if(shouyijineend!=null) ew.le("shouyijine", shouyijineend);
        if(pingtaichouchengstart!=null) ew.ge("pingtaichoucheng", pingtaichouchengstart);
        if(pingtaichouchengend!=null) ew.le("pingtaichoucheng", pingtaichouchengend);
        if(yongjinjinestart!=null) ew.ge("yongjinjine", yongjinjinestart);
        if(yongjinjineend!=null) ew.le("yongjinjine", yongjinjineend);
        if(chuangjianshijianstart!=null) ew.ge("chuangjianshijian", chuangjianshijianstart);
        if(chuangjianshijianend!=null) ew.le("chuangjianshijian", chuangjianshijianend);

        //查询结果
		PageUtils page = daitixianyongjinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, daitixianyongjin), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DaitixianyongjinEntity daitixianyongjin){
       	QueryWrapper<DaitixianyongjinEntity> ew = new QueryWrapper<DaitixianyongjinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( daitixianyongjin, "daitixianyongjin"));
        return R.ok().put("data", daitixianyongjinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DaitixianyongjinEntity daitixianyongjin){
        QueryWrapper< DaitixianyongjinEntity> ew = new QueryWrapper< DaitixianyongjinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( daitixianyongjin, "daitixianyongjin"));
		DaitixianyongjinView daitixianyongjinView =  daitixianyongjinService.selectView(ew);
		return R.ok("查询待提现佣金成功").put("data", daitixianyongjinView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DaitixianyongjinEntity daitixianyongjin = daitixianyongjinService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(daitixianyongjin,deSens);
        return R.ok().put("data", daitixianyongjin);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DaitixianyongjinEntity daitixianyongjin = daitixianyongjinService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(daitixianyongjin,deSens);
        return R.ok().put("data", daitixianyongjin);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DaitixianyongjinEntity daitixianyongjin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daitixianyongjin);
        daitixianyongjinService.save(daitixianyongjin);
        return R.ok().put("data",daitixianyongjin.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DaitixianyongjinEntity daitixianyongjin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daitixianyongjin);
        daitixianyongjinService.save(daitixianyongjin);
        return R.ok().put("data",daitixianyongjin.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DaitixianyongjinEntity daitixianyongjin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daitixianyongjin);
        //全部更新
        daitixianyongjinService.updateById(daitixianyongjin);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        daitixianyongjinService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
