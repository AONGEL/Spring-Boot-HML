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
 * 工作人员
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
@TableName("gongzuorenyuan")
@Data
public class GongzuorenyuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public GongzuorenyuanEntity() {
		
	}
	
	public GongzuorenyuanEntity(T t) {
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
	 * 姓名
	 */
							private String xingming;
	
	/**
	 * 照片
	 */
							private String zhaopian;
	
	/**
	 * 性别
	 */
							private String xingbie;
	
	/**
	 * 年龄
	 */
							private Integer nianling;
	
	/**
	 * 联系电话
	 */
							private String lianxidianhua;
	
	/**
	 * 职务
	 */
							private String zhiwu;
	
	/**
	 * 就职状态
	 */
							private String jiuzhizhuangtai;
	
	/**
	 * 入职日期
	 */
							private String ruzhiriqi;
	
	/**
	 * 负责区域/球队
	 */
							private String fuzequyu;
	
	/**
	 * 个人简介
	 */
							private String gerenjianjie;
	
	/**
	 * 更新时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date gengxinshijian;
	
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
