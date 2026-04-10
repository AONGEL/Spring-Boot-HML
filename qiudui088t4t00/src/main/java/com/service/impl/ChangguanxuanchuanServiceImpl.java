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


import com.dao.ChangguanxuanchuanDao;
import com.entity.ChangguanxuanchuanEntity;
import com.service.ChangguanxuanchuanService;
import com.entity.vo.ChangguanxuanchuanVO;
import com.entity.view.ChangguanxuanchuanView;

@Service("changguanxuanchuanService")
public class ChangguanxuanchuanServiceImpl extends ServiceImpl<ChangguanxuanchuanDao, ChangguanxuanchuanEntity> implements ChangguanxuanchuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangguanxuanchuanEntity> page = this.selectPage(
                new Query<ChangguanxuanchuanEntity>(params).getPage(),
                new EntityWrapper<ChangguanxuanchuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChangguanxuanchuanEntity> wrapper) {
		  Page<ChangguanxuanchuanView> page =new Query<ChangguanxuanchuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ChangguanxuanchuanVO> selectListVO(Wrapper<ChangguanxuanchuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangguanxuanchuanVO selectVO(Wrapper<ChangguanxuanchuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangguanxuanchuanView> selectListView(Wrapper<ChangguanxuanchuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangguanxuanchuanView selectView(Wrapper<ChangguanxuanchuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
