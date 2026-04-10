package com.dao;

import com.entity.KaifangrimenpiaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.KaifangrimenpiaoVO;
import com.entity.view.KaifangrimenpiaoView;


/**
 * 开放日门票
 * 
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public interface KaifangrimenpiaoDao extends BaseMapper<KaifangrimenpiaoEntity> {
	
	List<KaifangrimenpiaoVO> selectListVO(@Param("ew") Wrapper<KaifangrimenpiaoEntity> wrapper);
	
	KaifangrimenpiaoVO selectVO(@Param("ew") Wrapper<KaifangrimenpiaoEntity> wrapper);
	
	List<KaifangrimenpiaoView> selectListView(@Param("ew") Wrapper<KaifangrimenpiaoEntity> wrapper);

	List<KaifangrimenpiaoView> selectListView(Pagination page,@Param("ew") Wrapper<KaifangrimenpiaoEntity> wrapper);

	
	KaifangrimenpiaoView selectView(@Param("ew") Wrapper<KaifangrimenpiaoEntity> wrapper);
	

}
