package com.example.hellospring.repository;

import com.example.hellospring.domain.Message;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    // Вариант для демонстрации N+1: один SELECT по сообщениям, потом ленивые догрузки авторов
    List<Message> findTop30ByOrderByCreatedAtDesc();

    // Оптимизированный вариант: одним запросом подтягиваем автора (аналог JOIN FETCH)
    @EntityGraph(attributePaths = "author")
    List<Message> findFirst30ByOrderByCreatedAtDesc();
}
