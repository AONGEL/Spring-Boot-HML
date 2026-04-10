package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.KaifangrimenpiaoEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.KaifangrimenpiaoVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.KaifangrimenpiaoView;


/**
 * 开放日门票
 *
 * @author 
 * @email 
 * @date 2026-03-17 16:37:43
 */
public interface KaifangrimenpiaoService extends IService<KaifangrimenpiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KaifangrimenpiaoVO> selectListVO(Wrapper<KaifangrimenpiaoEntity> wrapper);
   	
   	KaifangrimenpiaoVO selectVO(@Param("ew") Wrapper<KaifangrimenpiaoEntity> wrapper);
   	
   	List<KaifangrimenpiaoView> selectListView(Wrapper<KaifangrimenpiaoEntity> wrapper);
   	
   	KaifangrimenpiaoView selectView(@Param("ew") Wrapper<KaifangrimenpiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KaifangrimenpiaoEntity> wrapper);

   	

}

