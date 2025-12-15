package com.chaoshan.service.souvenir;

import com.chaoshan.entity.Souvenir;
import com.chaoshan.mapper.home.SouvenirMapper;
import com.chaoshan.utils.SouvenirImageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;

@Service
public class SouvenirServiceImpl implements SouvenirService {

    @Autowired
    private SouvenirMapper souvenirMapper;

    @Override
    public HashMap<String, Object> getAllSouvenirs() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            // 1. 查询数据库原始数据
            List<Souvenir> souvenirList = souvenirMapper.selectAllSouvenirs();
            // 2. 处理图片 URL（核心：与 HomeSouvenir 保持一致）
            SouvenirImageUtils.handleSouvenirImgUrls(souvenirList);

            result.put("code", 200);
            result.put("message", "获取所有周边成功");
            result.put("data", souvenirList); // 返回处理后的数据
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取所有周边失败：" + e.getMessage());
            result.put("data", null);
        }
        return result;
    }

    @Override
    public List<Souvenir> getHotSouvenirs() {
        // 1. 查询热门周边
        List<Souvenir> hotSouvenirs = souvenirMapper.selectHotSouvenirs();
        // 2. 处理图片 URL
        SouvenirImageUtils.handleSouvenirImgUrls(hotSouvenirs);
        return hotSouvenirs;
    }

    @Override
    public Souvenir getSouvenirById(Long souvenirId) {
        if (souvenirId == null || souvenirId <= 0 || souvenirId > Integer.MAX_VALUE) {
            return null;
        }
        // 1. 按 ID 查询周边
        Souvenir souvenir = souvenirMapper.selectSouvenirById(souvenirId.intValue());
        // 2. 处理单个周边的图片 URL
        SouvenirImageUtils.handleSingleSouvenirImgUrl(souvenir);
        return souvenir;
    }
}




