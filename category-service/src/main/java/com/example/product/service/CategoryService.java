package com.example.product.service;

import com.example.product.model.Category;
import com.example.product.model.CategoryEvent;
import com.example.product.repository.CategoryRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public List<Category> findAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    // 카테고리 생성 또는 수정
    public Category saveOrUpdateCategory(Category category) {
        String operation = category.getId() == null ? "CREATE" : "UPDATE";

        Category savedCategory = categoryRepository.save(category);

        // 🟢 데이터 변경 후 RabbitMQ 이벤트 발행
        CategoryEvent event = new CategoryEvent(
                savedCategory.getId(),
                savedCategory.getName(),
                savedCategory.getDescription(),
                operation
        );
        rabbitTemplate.convertAndSend(exchangeName, routingKey, event);

        return savedCategory;
    }

    // 카테고리 삭제
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);

        // 🟢 데이터 삭제 후 RabbitMQ 이벤트 발행
        CategoryEvent event = new CategoryEvent(
                id,
                null,
                null,
                "DELETE"
        );
        rabbitTemplate.convertAndSend(exchangeName, routingKey, event);
    }
}
