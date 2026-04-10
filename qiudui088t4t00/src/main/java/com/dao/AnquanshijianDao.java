package com.dao;

import com.entity.AnquanshijianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.AnquanshijianVO;
import com.entity.view.AnquanshijianView;


/**
 * 安全事件
 * 
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public interface AnquanshijianDao extends BaseMapper<AnquanshijianEntity> {
	
	List<AnquanshijianVO> selectListVO(@Param("ew") Wrapper<AnquanshijianEntity> wrapper);
	
	AnquanshijianVO selectVO(@Param("ew") Wrapper<AnquanshijianEntity> wrapper);
	
	List<AnquanshijianView> selectListView(@Param("ew") Wrapper<AnquanshijianEntity> wrapper);

	List<AnquanshijianView> selectListView(Pagination page,@Param("ew") Wrapper<AnquanshijianEntity> wrapper);

	
	AnquanshijianView selectView(@Param("ew") Wrapper<AnquanshijianEntity> wrapper);
	

}
