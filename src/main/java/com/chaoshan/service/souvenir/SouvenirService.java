package com.chaoshan.service.souvenir;

import com.chaoshan.entity.Souvenir;
import java.util.HashMap;
import java.util.List;

public interface SouvenirService {

    HashMap<String, Object> getAllSouvenirs();

    List<Souvenir> getHotSouvenirs();

    Souvenir getSouvenirById(Long souvenirId);
}




