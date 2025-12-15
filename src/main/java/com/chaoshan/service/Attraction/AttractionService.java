package com.chaoshan.service.Attraction;

import com.chaoshan.entity.Attraction;
import java.util.HashMap;
import java.util.List;

public interface AttractionService {

    HashMap<String, Object> getAllAttractions();

    List<Attraction> getHotAttractions();

    Attraction getAttractionById(Long attractionId);
}





