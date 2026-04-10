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
 * 场馆宣传
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
@TableName("changguanxuanchuan")
@Data
public class ChangguanxuanchuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ChangguanxuanchuanEntity() {
		
	}
	
	public ChangguanxuanchuanEntity(T t) {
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
	 * 宣传海报
	 */
							private String xuanchuanhaibao;
	
	/**
	 * 宣传标题
	 */
							private String xuanchuanbiaoti;
	
	/**
	 * 宣传类型
	 */
							private String xuanchuanleixing;
	
	/**
	 * 开放日期
	 */
							private String kaifangriqi;
	
	/**
	 * 开放时段
	 */
							private String kaifangshiduan;
	
	/**
	 * 视频素材
	 */
							private String shipinsucai;
	
	/**
	 * 宣传内容
	 */
							private String xuanchuanneirong;
	
	/**
	 * 宣传简介
	 */
							private String xuanchuanjianjie;
	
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
