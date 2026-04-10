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

import com.entity.SaishihuodongEntity;
import com.entity.view.SaishihuodongView;

import com.service.SaishihuodongService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 赛事活动
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@RestController
@RequestMapping("/saishihuodong")
public class SaishihuodongController {
    @Autowired
    private SaishihuodongService saishihuodongService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SaishihuodongEntity saishihuodong,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiuduiguanliyuan")) {
			saishihuodong.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<SaishihuodongEntity> ew = new EntityWrapper<SaishihuodongEntity>();


        //查询结果
		PageUtils page = saishihuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishihuodong), params), params));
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
    public R list(@RequestParam Map<String, Object> params,SaishihuodongEntity saishihuodong,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date richengkaishiriqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date richengkaishiriqiend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date richengjieshuriqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date richengjieshuriqiend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishiduanstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishiduanend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieshushiduanstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieshushiduanend,
                @RequestParam(required = false) Double kerongrenshustart,
                @RequestParam(required = false) Double kerongrenshuend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<SaishihuodongEntity> ew = new EntityWrapper<SaishihuodongEntity>();
        if(richengkaishiriqistart!=null) ew.ge("richengkaishiriqi", richengkaishiriqistart);
        if(richengkaishiriqiend!=null) ew.le("richengkaishiriqi", richengkaishiriqiend);
        if(richengjieshuriqistart!=null) ew.ge("richengjieshuriqi", richengjieshuriqistart);
        if(richengjieshuriqiend!=null) ew.le("richengjieshuriqi", richengjieshuriqiend);
        if(kaishishiduanstart!=null) ew.ge("kaishishiduan", kaishishiduanstart);
        if(kaishishiduanend!=null) ew.le("kaishishiduan", kaishishiduanend);
        if(jieshushiduanstart!=null) ew.ge("jieshushiduan", jieshushiduanstart);
        if(jieshushiduanend!=null) ew.le("jieshushiduan", jieshushiduanend);
        if(kerongrenshustart!=null) ew.ge("kerongrenshu", kerongrenshustart);
        if(kerongrenshuend!=null) ew.le("kerongrenshu", kerongrenshuend);
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);

        //查询结果
		PageUtils page = saishihuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishihuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SaishihuodongEntity saishihuodong){
       	EntityWrapper<SaishihuodongEntity> ew = new EntityWrapper<SaishihuodongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( saishihuodong, "saishihuodong"));
        return R.ok().put("data", saishihuodongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SaishihuodongEntity saishihuodong){
        EntityWrapper< SaishihuodongEntity> ew = new EntityWrapper< SaishihuodongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( saishihuodong, "saishihuodong"));
		SaishihuodongView saishihuodongView =  saishihuodongService.selectView(ew);
		return R.ok("查询赛事活动成功").put("data", saishihuodongView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SaishihuodongEntity saishihuodong = saishihuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishihuodong,deSens);
        return R.ok().put("data", saishihuodong);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SaishihuodongEntity saishihuodong = saishihuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishihuodong,deSens);
        return R.ok().put("data", saishihuodong);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增赛事活动")
    public R save(@RequestBody SaishihuodongEntity saishihuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishihuodong);
        saishihuodongService.insert(saishihuodong);
        return R.ok().put("data",saishihuodong.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增赛事活动")
    @RequestMapping("/add")
    public R add(@RequestBody SaishihuodongEntity saishihuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishihuodong);
        saishihuodongService.insert(saishihuodong);
        return R.ok().put("data",saishihuodong.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改赛事活动")
    public R update(@RequestBody SaishihuodongEntity saishihuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishihuodong);
        //全部更新
        saishihuodongService.updateById(saishihuodong);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除赛事活动")
    public R delete(@RequestBody Long[] ids){
        saishihuodongService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
