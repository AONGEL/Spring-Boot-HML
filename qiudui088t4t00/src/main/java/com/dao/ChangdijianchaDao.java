package com.dao;

import com.entity.ChangdijianchaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChangdijianchaVO;
import com.entity.view.ChangdijianchaView;


/**
 * 场地检查
 * 
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public interface ChangdijianchaDao extends BaseMapper<ChangdijianchaEntity> {
	
	List<ChangdijianchaVO> selectListVO(@Param("ew") Wrapper<ChangdijianchaEntity> wrapper);
	
	ChangdijianchaVO selectVO(@Param("ew") Wrapper<ChangdijianchaEntity> wrapper);
	
	List<ChangdijianchaView> selectListView(@Param("ew") Wrapper<ChangdijianchaEntity> wrapper);

	List<ChangdijianchaView> selectListView(Pagination page,@Param("ew") Wrapper<ChangdijianchaEntity> wrapper);

	
	ChangdijianchaView selectView(@Param("ew") Wrapper<ChangdijianchaEntity> wrapper);
	

}
