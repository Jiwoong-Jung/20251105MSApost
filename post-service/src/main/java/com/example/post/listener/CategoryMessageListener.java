package com.example.post.listener;

import com.example.post.model.CategoryMirror;
import com.example.post.repository.CategoryMirrorRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoryMessageListener {

    @Autowired
    private CategoryMirrorRepository categoryMirrorRepository;

    @RabbitListener(queues = "${rabbitmq.category.queue}") // 설정 파일의 큐 이름
    public void handleCategoryUpdate(CategoryEvent event) {

        switch (event.getOperation()) {
            case "CREATE":
            case "UPDATE":
                // 생성/업데이트 시 미러 테이블에 반영
                CategoryMirror mirror = new CategoryMirror();
                mirror.setId(event.getId());
                mirror.setName(event.getName());
                categoryMirrorRepository.save(mirror);
                System.out.println("Category Mirror Updated/Created: ID " + event.getId());
                break;
            case "DELETE":
                // 삭제 시 미러 테이블에서 제거
                categoryMirrorRepository.deleteById(event.getId());
                System.out.println("Category Mirror Deleted: ID " + event.getId());
                break;
            default:
                System.out.println("Unknown category operation: " + event.getOperation());
        }
    }
}
