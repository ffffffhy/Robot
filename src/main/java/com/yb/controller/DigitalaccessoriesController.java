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
import com.yb.entity.OrdersEntity;
import com.yb.service.OrdersService;
import com.yb.utils.UserBasedCollaborativeFiltering;
import com.yb.algorithm.recommend.RecommendAlgorithmFactory;

import com.yb.entity.DigitalaccessoriesEntity;
import com.yb.entity.view.DigitalaccessoriesView;

import com.yb.service.DigitalaccessoriesService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 数码配件
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-08 21:41:40
 */
@RestController
@RequestMapping("/digitalaccessories")
public class DigitalaccessoriesController {
    @Autowired
    private DigitalaccessoriesService digitalaccessoriesService;

    @Autowired
    private StoreupService storeupService;

    @Autowired
    private OrdersService ordersService;








    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DigitalaccessoriesEntity digitalaccessories,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			digitalaccessories.setDianpumingcheng((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<DigitalaccessoriesEntity> ew = new QueryWrapper<DigitalaccessoriesEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);


        //查询结果
		PageUtils page = digitalaccessoriesService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, digitalaccessories), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DigitalaccessoriesEntity digitalaccessories,
                @RequestParam(required = false) Double salesstart,
                @RequestParam(required = false) Double salesend,
                @RequestParam(required = false) Double onelimittimesstart,
                @RequestParam(required = false) Double onelimittimesend,
                @RequestParam(required = false) Double alllimittimesstart,
                @RequestParam(required = false) Double alllimittimesend,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimeend,
                @RequestParam(required = false) Double clicknumstart,
                @RequestParam(required = false) Double clicknumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double totalscorestart,
                @RequestParam(required = false) Double totalscoreend,
                @RequestParam(required = false) Double onshelvesstart,
                @RequestParam(required = false) Double onshelvesend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DigitalaccessoriesEntity> ew = new QueryWrapper<DigitalaccessoriesEntity>();
        if(salesstart!=null) ew.ge("sales", salesstart);
        if(salesend!=null) ew.le("sales", salesend);
        if(onelimittimesstart!=null) ew.ge("onelimittimes", onelimittimesstart);
        if(onelimittimesend!=null) ew.le("onelimittimes", onelimittimesend);
        if(alllimittimesstart!=null) ew.ge("alllimittimes", alllimittimesstart);
        if(alllimittimesend!=null) ew.le("alllimittimes", alllimittimesend);
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(clicktimestart!=null) ew.ge("clicktime", clicktimestart);
        if(clicktimeend!=null) ew.le("clicktime", clicktimeend);
        if(clicknumstart!=null) ew.ge("clicknum", clicknumstart);
        if(clicknumend!=null) ew.le("clicknum", clicknumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(totalscorestart!=null) ew.ge("totalscore", totalscorestart);
        if(totalscoreend!=null) ew.le("totalscore", totalscoreend);
        if(onshelvesstart!=null) ew.ge("onshelves", onshelvesstart);
        if(onshelvesend!=null) ew.le("onshelves", onshelvesend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = digitalaccessoriesService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, digitalaccessories), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DigitalaccessoriesEntity digitalaccessories){
       	QueryWrapper<DigitalaccessoriesEntity> ew = new QueryWrapper<DigitalaccessoriesEntity>();
      	ew.allEq(MPUtil.allEQMapPre( digitalaccessories, "digitalaccessories"));
        return R.ok().put("data", digitalaccessoriesService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DigitalaccessoriesEntity digitalaccessories){
        QueryWrapper< DigitalaccessoriesEntity> ew = new QueryWrapper< DigitalaccessoriesEntity>();
 		ew.allEq(MPUtil.allEQMapPre( digitalaccessories, "digitalaccessories"));
		DigitalaccessoriesView digitalaccessoriesView =  digitalaccessoriesService.selectView(ew);
		return R.ok("查询数码配件成功").put("data", digitalaccessoriesView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DigitalaccessoriesEntity digitalaccessories = digitalaccessoriesService.getById(id);
        if(null==digitalaccessories.getClicknum()){
            digitalaccessories.setClicknum(0);
        }
		digitalaccessories.setClicknum(digitalaccessories.getClicknum()+1);
		digitalaccessoriesService.updateById(digitalaccessories);
        digitalaccessories = digitalaccessoriesService.selectView(new QueryWrapper<DigitalaccessoriesEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(digitalaccessories,deSens);
        return R.ok().put("data", digitalaccessories);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DigitalaccessoriesEntity digitalaccessories = digitalaccessoriesService.getById(id);
        if(null==digitalaccessories.getClicknum()){
            digitalaccessories.setClicknum(0);
        }
		digitalaccessories.setClicknum(digitalaccessories.getClicknum()+1);
		digitalaccessoriesService.updateById(digitalaccessories);
        digitalaccessories = digitalaccessoriesService.selectView(new QueryWrapper<DigitalaccessoriesEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(digitalaccessories,deSens);
        return R.ok().put("data", digitalaccessories);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        DigitalaccessoriesEntity digitalaccessories = digitalaccessoriesService.getById(id);
        if(type.equals("1")) {
        	digitalaccessories.setThumbsupnum(digitalaccessories.getThumbsupnum()+1);
        } else {
        	digitalaccessories.setCrazilynum(digitalaccessories.getCrazilynum()+1);
        }
        digitalaccessoriesService.updateById(digitalaccessories);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DigitalaccessoriesEntity digitalaccessories, HttpServletRequest request){
        //ValidatorUtils.validateEntity(digitalaccessories);
        digitalaccessoriesService.save(digitalaccessories);
        return R.ok().put("data",digitalaccessories.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DigitalaccessoriesEntity digitalaccessories, HttpServletRequest request){
        //ValidatorUtils.validateEntity(digitalaccessories);
        digitalaccessoriesService.save(digitalaccessories);
        return R.ok().put("data",digitalaccessories.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DigitalaccessoriesEntity digitalaccessories, HttpServletRequest request){
        //ValidatorUtils.validateEntity(digitalaccessories);
        //全部更新
        digitalaccessoriesService.updateById(digitalaccessories);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<DigitalaccessoriesEntity> list = new ArrayList<DigitalaccessoriesEntity>();
        for(Long id : ids) {
            DigitalaccessoriesEntity digitalaccessories = digitalaccessoriesService.getById(id);
            digitalaccessories.setSfsh(sfsh);
            digitalaccessories.setShhf(shhf);
            list.add(digitalaccessories);
        }
        digitalaccessoriesService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        digitalaccessoriesService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 提醒接口
     */
	@RequestMapping("/remind/{columnName}/{type}")
	public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request,
						 @PathVariable("type") String type,@RequestParam Map<String, Object> map) {

        QueryWrapper<DigitalaccessoriesEntity> wrapper = new QueryWrapper<DigitalaccessoriesEntity>();

        // 从map中获取remindStart和remindEnd，组装提醒过滤条件
        Object remindStart = map.get("remindstart") != null ? map.get("remindstart").toString() : null;
        Object remindEnd = map.get("remindend") != null ? map.get("remindend").toString() : null;
    switch (type) {
        case "1":

            if (remindStart != null && remindEnd != null) {
                if (Double.parseDouble(remindStart.toString()) < Double.parseDouble(remindEnd.toString())) {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, remindStart).le(columnName, remindEnd));
                } else {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, remindStart).or().le(columnName, remindEnd));
                }
            } else if (remindStart == null && remindEnd != null) {
                wrapper.and(wrapper1 -> wrapper1.le(columnName, remindEnd));
            } else if (remindStart != null && remindEnd == null) {
                wrapper.and(wrapper1 -> wrapper1.ge(columnName, remindStart));
            }
            break;
        case "2":
            Date startDate;
            Date endDate;
            if (null != remindStart) {
                Calendar c = Calendar.getInstance();
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, Integer.parseInt(remindStart.toString()));
                startDate = c.getTime();
            } else {
                startDate = null;
            }
            if (null != remindEnd) {
                Calendar c = Calendar.getInstance();
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, Integer.parseInt(remindEnd.toString()));
                endDate = c.getTime();
            } else {
                endDate = null;
            }
            if (startDate != null && endDate != null) {
                if (startDate.before(endDate)) {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, startDate).le(columnName, endDate));
                } else {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, startDate).or().le(columnName, endDate));
                }
            } else if (startDate == null && endDate != null) {
                wrapper.and(wrapper1 -> wrapper1.le(columnName, endDate));
            } else if (startDate != null && endDate == null) {
                wrapper.and(wrapper1 -> wrapper1.ge(columnName, startDate));
            }
            break;
        case "3":
            wrapper.and(wrapper1 -> wrapper1.in(columnName, Arrays.asList(remindStart.toString().replace("，",",").split(","))));
            break;
    }

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
            wrapper.and(wrapper1 -> wrapper1.eq("dianpumingcheng", (String)request.getSession().getAttribute("username")));
		}
        //根据条件，查询结果
        List<DigitalaccessoriesEntity> list = digitalaccessoriesService.list(wrapper);
        Map<String,Object> res= new HashMap<>();
        res.put("count", list.size());
        res.put("data",list.stream().map(DigitalaccessoriesEntity::getAccessoryname).collect(Collectors.toList()));
        return R.ok(res);
	}
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DigitalaccessoriesEntity digitalaccessories, HttpServletRequest request,String pre){
        QueryWrapper<DigitalaccessoriesEntity> ew = new QueryWrapper<DigitalaccessoriesEntity>();
        ew.eq("onshelves","1");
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
		params.put("sort", "clicknum");
        params.put("order", "desc");

		PageUtils page = digitalaccessoriesService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, digitalaccessories), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 协同算法（基于用户的协同算法：购买、收藏、关注）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,DigitalaccessoriesEntity digitalaccessories, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        Integer limit = params.get("limit") == null ? 10 : Integer.parseInt(params.get("limit").toString());
        //用户行为数据
        List<RecommendAlgorithmFactory.UserBehavior> userBehaviors = new ArrayList<>();
        // 查询订单数据
        userBehaviors.addAll(ordersService.list(new QueryWrapper<>()).stream().map(order -> {
            return new RecommendAlgorithmFactory.UserBehavior(order.getUserid(), order.getGoodid());
        }).collect(Collectors.toList()));
        // 查询收藏/关注数据
        userBehaviors.addAll(storeupService.list(new QueryWrapper<StoreupEntity>().eq("type", 1 ).eq("tablename", "digitalaccessories")).stream().map(storeup -> {
            return new RecommendAlgorithmFactory.UserBehavior(storeup.getUserid(), storeup.getRefid());
        }).collect(Collectors.toList()));
        // 查询点赞数据
        userBehaviors.addAll(storeupService.list(new QueryWrapper<StoreupEntity>().eq("type", 21).eq("tablename", "digitalaccessories")).stream().map(storeup -> {
            return new RecommendAlgorithmFactory.UserBehavior(storeup.getUserid(), storeup.getRefid());
        }).collect(Collectors.toList()));
        // 根据物品推荐用户
        // 用协 算法推荐物品id
        List<Long> recommendations = RecommendAlgorithmFactory.buildUserItemMatrix(userBehaviors).recommendItems(Long.parseLong(userId), limit);
        // 输出推荐结果
        System.out.println("Recommendations for " + userId + ":");
        recommendations.forEach(recommendation -> System.out.println(recommendation));
        QueryWrapper<DigitalaccessoriesEntity> ew = new QueryWrapper<DigitalaccessoriesEntity>();

        ew.eq("onshelves","1");
        if(recommendations!=null && recommendations.size()>0) {
            ew.in("id", recommendations);
            ew.last("order by FIELD(id, "+String.join(",", recommendations.stream().map(String::valueOf).collect(Collectors.toList()))+")");
        }
        // 根据协同结果查询结果并返回
        PageUtils page = digitalaccessoriesService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, digitalaccessories), params), params));
        List<DigitalaccessoriesEntity> pageList = (List<DigitalaccessoriesEntity>)page.getList();
        if(recommendations!=null && recommendations.size()>0 && pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            ew = new QueryWrapper<DigitalaccessoriesEntity>();
            ew.notIn("id", recommendations);
            ew.orderByAsc("id");
            ew.last("limit "+toAddNum);
            pageList.addAll(digitalaccessoriesService.list(ew));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);
        return R.ok().put("data", page);
    }


    // hasAlipay:否




}
