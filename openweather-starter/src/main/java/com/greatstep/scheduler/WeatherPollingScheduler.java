//package com.greatstep.scheduler;
//
//import static com.greatstep.config.CacheConfig.WEATHER_CACHE;
//
//import com.greatstep.config.OpenWeatherMapProperties;
//import com.greatstep.service.WeatherService;
//import java.util.Set;
//import java.util.concurrent.ConcurrentMap;
//import java.util.stream.Collectors;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.cache.CacheManager;
//import org.springframework.cache.concurrent.ConcurrentMapCache;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//public class WeatherPollingScheduler {
//
//    private final long rate;
//    private final CacheManager cacheManager;
//
//    private final WeatherService weatherService;
//
//    public WeatherPollingScheduler(OpenWeatherMapProperties openWeatherMapProperties, CacheManager cacheManager, WeatherService weatherService) {
//        this.cacheManager = cacheManager;
//        this.weatherService = weatherService;
//        this.rate = (long) openWeatherMapProperties.getCacheTtl() * 60 * 1000L;
//    }
//
////    @Scheduled(fixedRateString = "#{@weatherPollingScheduler.rate}")
//    @Scheduled(fixedRate = 20000)
//    public void refreshAllTrackedCities() {
//        ConcurrentMapCache cache = (ConcurrentMapCache) cacheManager.getCache(WEATHER_CACHE);
//        if (cache != null) {
//            ConcurrentMap<Object, Object> nativeCache = cache.getNativeCache();
//            Set<Object> keys = nativeCache.keySet();
//            Set<String> keysSet = keys.stream().map(Object::toString).collect(Collectors.toSet());
//            weatherService.evictAllWeatherCache();
//           keysSet.forEach(key -> weatherService.getTemperature(key, null));
//        }
//
//
//    }
//
//}
//
