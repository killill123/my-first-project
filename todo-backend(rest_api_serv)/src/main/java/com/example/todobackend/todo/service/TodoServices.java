package com.example.todobackend.todo.service;



import com.example.todobackend.todo.domain.ToDo;
import com.example.todobackend.todo.dto.WriteDto;
import com.example.todobackend.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

    @Service
    @RequiredArgsConstructor
    public class TodoServices {
        private final TodoRepository todoRepository;

        public Page<ToDo> findAll(Pageable pageable){
            return todoRepository.findAll(pageable);
        }
        public ToDo findOne(Long id){
            return todoRepository.findById(id).orElseThrow(()->new IllegalCallerException("해당 일정을 찾을 수 없음"));
        }

        public ToDo write(WriteDto dto){
            ToDo set = ToDo.builder()
                    .title(dto.getTitle())
                    .importance(dto.getImportance())
                    .completed(Boolean.FALSE)
                    .build();
            return todoRepository.save(set);
        }

        public void delete(Long id){
            ToDo doto =todoRepository.findById(id).orElseThrow(
                    ()->new IllegalCallerException("해당 일정을 찾을 수 없음")
                    );
            todoRepository.delete(doto);
        }
        @Transactional
        public ToDo config(WriteDto dto, Long id){
            ToDo toDo =todoRepository.findById(id).orElseThrow(
                    ()->new IllegalCallerException("해당 일정을 찾을 수 없음")
            );
            toDo.setTitle(dto.getTitle());
            toDo.setImportance(dto.getImportance());
            return toDo;
        }

}
