package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.KaifangrimenpiaoDao;
import com.entity.KaifangrimenpiaoEntity;
import com.service.KaifangrimenpiaoService;
import com.entity.vo.KaifangrimenpiaoVO;
import com.entity.view.KaifangrimenpiaoView;

@Service("kaifangrimenpiaoService")
public class KaifangrimenpiaoServiceImpl extends ServiceImpl<KaifangrimenpiaoDao, KaifangrimenpiaoEntity> implements KaifangrimenpiaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KaifangrimenpiaoEntity> page = this.selectPage(
                new Query<KaifangrimenpiaoEntity>(params).getPage(),
                new EntityWrapper<KaifangrimenpiaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KaifangrimenpiaoEntity> wrapper) {
		  Page<KaifangrimenpiaoView> page =new Query<KaifangrimenpiaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<KaifangrimenpiaoVO> selectListVO(Wrapper<KaifangrimenpiaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KaifangrimenpiaoVO selectVO(Wrapper<KaifangrimenpiaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KaifangrimenpiaoView> selectListView(Wrapper<KaifangrimenpiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KaifangrimenpiaoView selectView(Wrapper<KaifangrimenpiaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
