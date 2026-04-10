package com.dao;

import com.entity.QiumiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.QiumiVO;
import com.entity.view.QiumiView;


/**
 * 球迷
 * 
 * @author 
 * @email 
 * @date 2026-03-17 16:37:41
 */
public interface QiumiDao extends BaseMapper<QiumiEntity> {
	
	List<QiumiVO> selectListVO(@Param("ew") Wrapper<QiumiEntity> wrapper);
	
	QiumiVO selectVO(@Param("ew") Wrapper<QiumiEntity> wrapper);
	
	List<QiumiView> selectListView(@Param("ew") Wrapper<QiumiEntity> wrapper);

	List<QiumiView> selectListView(Pagination page,@Param("ew") Wrapper<QiumiEntity> wrapper);

	
	QiumiView selectView(@Param("ew") Wrapper<QiumiEntity> wrapper);
	

}
