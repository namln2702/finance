package org.example.qltm.ctr;

import org.example.qltm.svc.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("home")
public class Home {

    @Autowired
    private RedisService redisService;

    @PostMapping("/test/{key}")
    public void saveRedis(@PathVariable String key){
        redisService.saveData(key, "Nguyen Phuong");
    }

    @PostMapping("/deleteRedis/{key}")
    public boolean deleteRedis(@PathVariable String key){
        redisService.deleteDate(key);
        return true;
    }

    @PostMapping("/getRedis/{key}")
    public String getRedis(@PathVariable String key){
        Object output = redisService.getData(key);
        if (output instanceof String){
            return (String) output;
        }

        return "Data invalidation";
    }


}
