package com.entity.view;

import com.entity.GongzuorenyuanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 工作人员
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-17 16:37:42
 */
@TableName("gongzuorenyuan")
public class GongzuorenyuanView  extends GongzuorenyuanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GongzuorenyuanView(){
	}
 
 	public GongzuorenyuanView(GongzuorenyuanEntity gongzuorenyuanEntity){
 	try {
			BeanUtils.copyProperties(this, gongzuorenyuanEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
