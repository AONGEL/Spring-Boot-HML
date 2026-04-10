package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import cn.hutool.core.annotation.Alias;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 赛事活动
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@TableName("saishihuodong")
@Data
public class SaishihuodongEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public SaishihuodongEntity() {
		
	}
	
	public SaishihuodongEntity(T t) {
		try {
			BeanUtils.copyProperties(t, this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 场地名称
	 */
							private String changdimingcheng;
	
	/**
	 * 赛事名称
	 */
							private String saishimingcheng;
	
	/**
	 * 赛事海报
	 */
							private String saishihaibao;
	
	/**
	 * 活动类型
	 */
							private String huodongleixing;
	
	/**
	 * 日程开始日期
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date richengkaishiriqi;
	
	/**
	 * 日程结束日期
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date richengjieshuriqi;
	
	/**
	 * 开始时段
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
					private Date kaishishiduan;
	
	/**
	 * 结束时段
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
					private Date jieshushiduan;
	
	/**
	 * 可容人数
	 */
							private Integer kerongrenshu;
	
	/**
	 * 活动简介
	 */
							private String huodongjianjie;
	
	/**
	 * 活动详情
	 */
							private String huodongxiangqing;
	
	/**
	 * 发布时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date fabushijian;
	
	/**
	 * 账号
	 */
							private String zhanghao;
	
	/**
	 * 负责人
	 */
							private String fuzeren;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
