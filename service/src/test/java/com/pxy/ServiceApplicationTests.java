package com.pxy;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pxy.entity.User;
import com.pxy.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;


@SpringBootTest
class ServiceApplicationTests {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private UserMapper userMapper;

    @Test
    void contextLoads() {
        Page<User> page=new Page<>(0,2);

        Page<User> userPage=userMapper.selectPage(page,null);
        // 3. 获取分页结果
        List<User> users = userPage.getRecords();  // 当前页数据
        long total = userPage.getTotal();          // 总记录数
        long pages = userPage.getPages();          // 总页数
        long current = userPage.getCurrent();      // 当前页
        long size = userPage.getSize();            // 每页记录数
        System.out.println(users);
        System.out.println(total);
        System.out.println(pages);
        System.out.println(current);
        System.out.println(size);
    }

    Long getSerNumber(String key){
        key="seckill:";
        //生成唯一性id
        //获取某年某月某日时间戳(秒)
        LocalDateTime time = LocalDateTime.of(2022,1, 1,0,0);
        Long oldTime = time.toEpochSecond(ZoneOffset.UTC);
        //获取当前时间戳(秒)
        LocalDateTime now = LocalDateTime.now();
        Long nowTime = now.toEpochSecond(ZoneOffset.UTC);
        //生成时间戳
        Long sendTime = nowTime - oldTime;

        //获取当前年月日作为key后缀(方便后续统计)
        String date= DateTimeFormatter.ofPattern("yyyy:MM:dd").format(now);
        //通过redis自增获取序列号
        Long count=stringRedisTemplate.opsForValue().increment(key+date);

        //拼接时间戳和序列号
        return sendTime << 32 | count;
    }
}


