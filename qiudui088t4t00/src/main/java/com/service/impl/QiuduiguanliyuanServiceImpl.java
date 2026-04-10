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


import com.dao.QiuduiguanliyuanDao;
import com.entity.QiuduiguanliyuanEntity;
import com.service.QiuduiguanliyuanService;
import com.entity.vo.QiuduiguanliyuanVO;
import com.entity.view.QiuduiguanliyuanView;

@Service("qiuduiguanliyuanService")
public class QiuduiguanliyuanServiceImpl extends ServiceImpl<QiuduiguanliyuanDao, QiuduiguanliyuanEntity> implements QiuduiguanliyuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QiuduiguanliyuanEntity> page = this.selectPage(
                new Query<QiuduiguanliyuanEntity>(params).getPage(),
                new EntityWrapper<QiuduiguanliyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QiuduiguanliyuanEntity> wrapper) {
		  Page<QiuduiguanliyuanView> page =new Query<QiuduiguanliyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<QiuduiguanliyuanVO> selectListVO(Wrapper<QiuduiguanliyuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public QiuduiguanliyuanVO selectVO(Wrapper<QiuduiguanliyuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<QiuduiguanliyuanView> selectListView(Wrapper<QiuduiguanliyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QiuduiguanliyuanView selectView(Wrapper<QiuduiguanliyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
