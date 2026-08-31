package com.demo.java_redis;

import com.demo.java_redis.utils.RedisUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@SpringBootTest
class JavaRedisApplicationTests {

	@Autowired
	private RedisUtils redisUtils;

	@Test
	void setRedis(){
		String key = "test:set1";
		Map<String, Object> value = new HashMap<>();
		value.put("test","user");
		redisUtils.set(key,value);
	}

	@Test
	void setRedisForTime(){
		String key = "test:set3";
//		Map<String, Object> value = new HashMap<>();
//		value.put("test","user");
		String value = "1111";
		long time = 10L;
		redisUtils.set(key,value,time, TimeUnit.MINUTES);
	}


	@Test
	void get(){
		String key = "test:set3";
		System.out.println(redisUtils.get(key));
		System.out.println(redisUtils.get(key).getClass());

		System.out.println(redisUtils.get(key).toString().getClass());
	}

	@Test
	void getString(){
		String key = "test:set3";
		System.out.println(redisUtils.getString(key));
	}


	@Test
	void delete(){
		String key = "test:set1";
		System.out.println(redisUtils.delete(key) ? "删除成功":"删除失败");
	}

	@Test
	void hasKay(){
		String key = "test:set1";
		System.out.println(redisUtils.hasKay(key) ? "存在" : "不存在");
	}
}
