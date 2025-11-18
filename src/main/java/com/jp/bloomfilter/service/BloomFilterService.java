package com.jp.bloomfilter.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.Protocol;

import org.springframework.stereotype.Service;
import redis.clients.jedis.Jedis;

@Service
public class BloomFilterService {

    private final Jedis jedis;
    private final String FILTER = "email-filter";

    public BloomFilterService(Jedis jedis) {
        this.jedis = jedis;

        try {
            jedis.sendCommand(BFCommand.RESERVE, FILTER, "0.01", "1000000");
        } catch (Exception ignored) {
        }
    }

    public boolean add(String value) {
        Object result = jedis.sendCommand(BFCommand.ADD, FILTER, value);
        return "1".equals(result.toString());
    }

    public boolean mightContain(String value) {
        Object result = jedis.sendCommand(BFCommand.EXISTS, FILTER, value);
        return "1".equals(result.toString());
    }
}
