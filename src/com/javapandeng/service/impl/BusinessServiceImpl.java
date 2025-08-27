package com.javapandeng.service.impl;

import com.javapandeng.base.BaseDao;
import com.javapandeng.base.BaseServiceImpl;
import com.javapandeng.mapper.BusinessMapper;
import com.javapandeng.po.Business;
import com.javapandeng.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BusinessServiceImpl extends BaseServiceImpl<Business> implements BusinessService {
    @Autowired
    BusinessMapper businessMapper;

    @Override
    public BaseDao<Business> getBaseDao() {
        return businessMapper;
    }
}
