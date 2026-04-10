package com.dao;

import com.entity.QiuduiguanliyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.QiuduiguanliyuanVO;
import com.entity.view.QiuduiguanliyuanView;


/**
 * 球队管理员
 * 
 * @author 
 * @email 
 * @date 2026-03-17 16:37:41
 */
public interface QiuduiguanliyuanDao extends BaseMapper<QiuduiguanliyuanEntity> {
	
	List<QiuduiguanliyuanVO> selectListVO(@Param("ew") Wrapper<QiuduiguanliyuanEntity> wrapper);
	
	QiuduiguanliyuanVO selectVO(@Param("ew") Wrapper<QiuduiguanliyuanEntity> wrapper);
	
	List<QiuduiguanliyuanView> selectListView(@Param("ew") Wrapper<QiuduiguanliyuanEntity> wrapper);

	List<QiuduiguanliyuanView> selectListView(Pagination page,@Param("ew") Wrapper<QiuduiguanliyuanEntity> wrapper);

	
	QiuduiguanliyuanView selectView(@Param("ew") Wrapper<QiuduiguanliyuanEntity> wrapper);
	

}
