package com.example.hellospring.service;

import com.example.hellospring.domain.Message;
import com.example.hellospring.domain.User;
import com.example.hellospring.repository.MessageRepository;
import com.example.hellospring.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messages;
    private final UserRepository users;

    public MessageService(MessageRepository messages, UserRepository users) {
        this.messages = messages;
        this.users = users;
    }

    /** Публичный метод, который дергает CommandLineRunner в HelloSpringApplication */
    @Transactional
    public void seed() {
        if (users.count() == 0 && messages.count() == 0) {
            User alice = users.save(new User("Alice"));
            User bob   = users.save(new User("Bob"));

            messages.save(new Message("Hello, JPA and Hibernate!", alice));
            messages.save(new Message("This uses Spring Data JPA interface.", bob));
            messages.save(new Message("Relationships are now managed by ORM.", alice));
        }
    }

    @Transactional
    public Message saveMessage(String content, String username) {
        User author = users.findByUsername(username)
                .orElseGet(() -> users.save(new User(username)));
        Message m = new Message(content, author);
        return messages.save(m);
    }

    /** Демонстрация N+1: сначала берем 30 сообщений, авторы догружаются лениво */
    @Transactional
    public List<Message> getLatestMessagesNPlus1() {
        List<Message> list = messages.findTop30ByOrderByCreatedAtDesc();
        // дергаем ленивое поле, чтобы в логах было видно дополнительные SELECT'ы
        list.forEach(m -> m.getAuthor().getUsername());
        return list;
    }

    /** Оптимизация: одним запросом подтягиваем авторов (@EntityGraph в репозитории) */
    @Transactional
    public List<Message> getLatestMessagesOptimized() {
        return messages.findFirst30ByOrderByCreatedAtDesc();
    }

    /** Для демонстрации LazyInitializationException — без @Transactional */
    public Message getMessageToFail(Long id) {
        return messages.findById(id).orElseThrow();
    }
}
