package ir.salami.bloom.service;

import org.redisson.api.RBloomFilter;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

@Service
public class BloomFilterService {


    private final RedissonClient redissonClient;
    private RBloomFilter<String> bloomFilter;

    public BloomFilterService(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    public synchronized RBloomFilter<String> getFilter() {
        if (bloomFilter == null) {
            bloomFilter = redissonClient.getBloomFilter("my-bloom");
            bloomFilter.tryInit(10000, 0.01);
        }
        return bloomFilter;
    }

    public void addData(String val) {
        getFilter().add(val);
    }

    public boolean checkAvailability(String val) {
        return getFilter().contains(val);
    }
}
