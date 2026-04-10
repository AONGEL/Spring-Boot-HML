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
 * 设备信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
@TableName("shebeixinxi")
@Data
public class ShebeixinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShebeixinxiEntity() {
		
	}
	
	public ShebeixinxiEntity(T t) {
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
	 * 设备名称
	 */
							private String shebeimingcheng;
	
	/**
	 * 设备封面
	 */
							private String shebeifengmian;
	
	/**
	 * 设备类型
	 */
							private String shebeileixing;
	
	/**
	 * 设备数量
	 */
							private Integer shebeishuliang;
	
	/**
	 * 存放位置
	 */
							private String cunfangweizhi;
	
	/**
	 * 设备状态
	 */
							private String shebeizhuangtai;
	
	/**
	 * 设备用途
	 */
							private String shebeiyongtu;
	
	/**
	 * 设备详情
	 */
							private String shebeixiangqing;
	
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
