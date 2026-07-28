package com.jsp.book.service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import com.jsp.book.dto.UserDto;
import com.jsp.book.entity.BookedTicket;

@Service
@ConditionalOnProperty(name = "app.redis.enabled", havingValue = "false", matchIfMissing = true)
public class InMemoryRedisService implements RedisService {

	private record CacheEntry<T>(T value, Instant expiresAt) {
		boolean isExpired() {
			return Instant.now().isAfter(expiresAt);
		}
	}

	private final Map<String, CacheEntry<Object>> cache = new ConcurrentHashMap<>();

	private void put(String key, Object value, Duration ttl) {
		cache.put(key, new CacheEntry<>(value, Instant.now().plus(ttl)));
	}

	@SuppressWarnings("unchecked")
	private <T> T get(String key, Class<T> type) {
		CacheEntry<Object> entry = cache.get(key);
		if (entry == null || entry.isExpired()) {
			cache.remove(key);
			return null;
		}
		Object value = entry.value();
		return type.isInstance(value) ? (T) value : null;
	}

	@Override
	public void saveUserDto(String email, UserDto userDto) {
		put("dto-" + email, userDto, Duration.ofMinutes(15));
	}

	@Override
	public void saveOtp(String email, int otp) {
		put("otp-" + email, otp, Duration.ofMinutes(2));
	}

	@Override
	public UserDto getUserDto(String email) {
		return get("dto-" + email, UserDto.class);
	}

	@Override
	public int getOtp(String email) {
		Integer otp = get("otp-" + email, Integer.class);
		return otp != null ? otp : 0;
	}

	@Override
	public void saveTicket(String orderId, BookedTicket ticket) {
		put(orderId, ticket, Duration.ofMinutes(15));
	}

	@Override
	public BookedTicket getTicket(String orderId) {
		return get(orderId, BookedTicket.class);
	}
}
