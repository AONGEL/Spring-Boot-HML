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

import com.entity.ChangdiyuyueEntity;
import com.entity.view.ChangdiyuyueView;

import com.service.ChangdiyuyueService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 场地预约
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
@RestController
@RequestMapping("/changdiyuyue")
public class ChangdiyuyueController {
    @Autowired
    private ChangdiyuyueService changdiyuyueService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChangdiyuyueEntity changdiyuyue,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiuduiguanliyuan")) {
			changdiyuyue.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ChangdiyuyueEntity> ew = new EntityWrapper<ChangdiyuyueEntity>();


        //查询结果
		PageUtils page = changdiyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdiyuyue), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChangdiyuyueEntity changdiyuyue,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date shiyongkaishishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date shiyongkaishishijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date shiyongjieshushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date shiyongjieshushijianend,
                @RequestParam(required = false) Double canyurenshustart,
                @RequestParam(required = false) Double canyurenshuend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ChangdiyuyueEntity> ew = new EntityWrapper<ChangdiyuyueEntity>();
        if(shiyongkaishishijianstart!=null) ew.ge("shiyongkaishishijian", shiyongkaishishijianstart);
        if(shiyongkaishishijianend!=null) ew.le("shiyongkaishishijian", shiyongkaishishijianend);
        if(shiyongjieshushijianstart!=null) ew.ge("shiyongjieshushijian", shiyongjieshushijianstart);
        if(shiyongjieshushijianend!=null) ew.le("shiyongjieshushijian", shiyongjieshushijianend);
        if(canyurenshustart!=null) ew.ge("canyurenshu", canyurenshustart);
        if(canyurenshuend!=null) ew.le("canyurenshu", canyurenshuend);

        //查询结果
		PageUtils page = changdiyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdiyuyue), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChangdiyuyueEntity changdiyuyue){
       	EntityWrapper<ChangdiyuyueEntity> ew = new EntityWrapper<ChangdiyuyueEntity>();
      	ew.allEq(MPUtil.allEQMapPre( changdiyuyue, "changdiyuyue"));
        return R.ok().put("data", changdiyuyueService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChangdiyuyueEntity changdiyuyue){
        EntityWrapper< ChangdiyuyueEntity> ew = new EntityWrapper< ChangdiyuyueEntity>();
 		ew.allEq(MPUtil.allEQMapPre( changdiyuyue, "changdiyuyue"));
		ChangdiyuyueView changdiyuyueView =  changdiyuyueService.selectView(ew);
		return R.ok("查询场地预约成功").put("data", changdiyuyueView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChangdiyuyueEntity changdiyuyue = changdiyuyueService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdiyuyue,deSens);
        return R.ok().put("data", changdiyuyue);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChangdiyuyueEntity changdiyuyue = changdiyuyueService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdiyuyue,deSens);
        return R.ok().put("data", changdiyuyue);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增场地预约")
    public R save(@RequestBody ChangdiyuyueEntity changdiyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdiyuyue);
        changdiyuyueService.insert(changdiyuyue);
        return R.ok().put("data",changdiyuyue.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增场地预约")
    @RequestMapping("/add")
    public R add(@RequestBody ChangdiyuyueEntity changdiyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdiyuyue);
        changdiyuyueService.insert(changdiyuyue);
        return R.ok().put("data",changdiyuyue.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改场地预约")
    public R update(@RequestBody ChangdiyuyueEntity changdiyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdiyuyue);
        //全部更新
        changdiyuyueService.updateById(changdiyuyue);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核场地预约")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ChangdiyuyueEntity> list = new ArrayList<ChangdiyuyueEntity>();
        for(Long id : ids) {
            ChangdiyuyueEntity changdiyuyue = changdiyuyueService.selectById(id);
            changdiyuyue.setSfsh(sfsh);
            changdiyuyue.setShhf(shhf);
            list.add(changdiyuyue);
        }
        changdiyuyueService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除场地预约")
    public R delete(@RequestBody Long[] ids){
        changdiyuyueService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
