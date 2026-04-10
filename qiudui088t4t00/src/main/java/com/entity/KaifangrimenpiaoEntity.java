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
 * 开放日门票
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
@TableName("kaifangrimenpiao")
@Data
public class KaifangrimenpiaoEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public KaifangrimenpiaoEntity() {
		
	}
	
	public KaifangrimenpiaoEntity(T t) {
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
	 * 赛事名称
	 */
							private String saishimingcheng;
	
	/**
	 * 活动类型
	 */
							private String huodongleixing;
	
	/**
	 * 赛事海报
	 */
							private String saishihaibao;
	
	/**
	 * 场地名称
	 */
							private String changdimingcheng;
	
	/**
	 * 开放时间
	 */
							private String kaifangshijian;
	
	/**
	 * 场地位置
	 */
							private String changdiweizhi;
	
	/**
	 * 票价类型
	 */
							private String piaojialeixing;
	
	/**
	 * 价格
	 */
							private Double price;
	
	/**
	 * 购票须知
	 */
							private String goupiaoxuzhi;
	
	/**
	 * 票务详情
	 */
							private String piaowuxiangqing;
	
	/**
	 * 发布时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date fabushijian;
	
	/**
	 * 座位总数
	 */
							private Integer number;
	
	/**
	 * 已选座位[用,号隔开]
	 */
							private String selected;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
