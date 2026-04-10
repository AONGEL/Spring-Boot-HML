package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.KaifangrimenpiaoEntity;
import com.entity.view.KaifangrimenpiaoView;

import com.service.KaifangrimenpiaoService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 开放日门票
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@RestController
@RequestMapping("/kaifangrimenpiao")
public class KaifangrimenpiaoController {
    @Autowired
    private KaifangrimenpiaoService kaifangrimenpiaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KaifangrimenpiaoEntity kaifangrimenpiao,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<KaifangrimenpiaoEntity> ew = new EntityWrapper<KaifangrimenpiaoEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);


        //查询结果
		PageUtils page = kaifangrimenpiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaifangrimenpiao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,KaifangrimenpiaoEntity kaifangrimenpiao,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianend,
                @RequestParam(required = false) Double numberstart,
                @RequestParam(required = false) Double numberend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<KaifangrimenpiaoEntity> ew = new EntityWrapper<KaifangrimenpiaoEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);
        if(numberstart!=null) ew.ge("number", numberstart);
        if(numberend!=null) ew.le("number", numberend);

        //查询结果
		PageUtils page = kaifangrimenpiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaifangrimenpiao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KaifangrimenpiaoEntity kaifangrimenpiao){
       	EntityWrapper<KaifangrimenpiaoEntity> ew = new EntityWrapper<KaifangrimenpiaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kaifangrimenpiao, "kaifangrimenpiao"));
        return R.ok().put("data", kaifangrimenpiaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KaifangrimenpiaoEntity kaifangrimenpiao){
        EntityWrapper< KaifangrimenpiaoEntity> ew = new EntityWrapper< KaifangrimenpiaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kaifangrimenpiao, "kaifangrimenpiao"));
		KaifangrimenpiaoView kaifangrimenpiaoView =  kaifangrimenpiaoService.selectView(ew);
		return R.ok("查询开放日门票成功").put("data", kaifangrimenpiaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KaifangrimenpiaoEntity kaifangrimenpiao = kaifangrimenpiaoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kaifangrimenpiao,deSens);
        return R.ok().put("data", kaifangrimenpiao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KaifangrimenpiaoEntity kaifangrimenpiao = kaifangrimenpiaoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kaifangrimenpiao,deSens);
        return R.ok().put("data", kaifangrimenpiao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增开放日门票")
    public R save(@RequestBody KaifangrimenpiaoEntity kaifangrimenpiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kaifangrimenpiao);
        kaifangrimenpiaoService.insert(kaifangrimenpiao);
        return R.ok().put("data",kaifangrimenpiao.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增开放日门票")
    @RequestMapping("/add")
    public R add(@RequestBody KaifangrimenpiaoEntity kaifangrimenpiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kaifangrimenpiao);
        kaifangrimenpiaoService.insert(kaifangrimenpiao);
        return R.ok().put("data",kaifangrimenpiao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改开放日门票")
    public R update(@RequestBody KaifangrimenpiaoEntity kaifangrimenpiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kaifangrimenpiao);
        //全部更新
        kaifangrimenpiaoService.updateById(kaifangrimenpiao);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除开放日门票")
    public R delete(@RequestBody Long[] ids){
        kaifangrimenpiaoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
