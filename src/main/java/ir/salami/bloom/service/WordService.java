package ir.salami.bloom.service;

import org.springframework.stereotype.Service;

@Service
public class WordService {

    private BloomFilterService filterService;
    private RedisService redisService;
    public WordService(BloomFilterService filterService, RedisService redisService) {
        this.filterService = filterService;
        this.redisService = redisService;
    }

    public boolean addWord(String word) {
        boolean result = filterService.checkAvailability(word);
        if (result) {
            filterService.addData(word);
            redisService.putKeyValue(word, word);
        }
        return result;
    }
}
