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
 * 安全事件
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@TableName("anquanshijian")
@Data
public class AnquanshijianEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public AnquanshijianEntity() {
		
	}
	
	public AnquanshijianEntity(T t) {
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
	 * 场地封面
	 */
							private String changdifengmian;
	
	/**
	 * 事件类型
	 */
							private String shijianleixing;
	
	/**
	 * 发生日期
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date fashengriqi;
	
	/**
	 * 发生时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
					private Date fashengshijian;
	
	/**
	 * 影响范围
	 */
							private String yingxiangfanwei;
	
	/**
	 * 事件描述
	 */
							private String shijianmiaoshu;
	
	/**
	 * 处理措施
	 */
							private String chulicuoshi;
	
	/**
	 * 登记时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date dengjishijian;
	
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
