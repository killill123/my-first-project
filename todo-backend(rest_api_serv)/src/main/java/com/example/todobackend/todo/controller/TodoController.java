    package com.example.todobackend.todo.controller;

    import com.example.todobackend.todo.domain.ToDo;
    import com.example.todobackend.todo.dto.WriteDto;
    import com.example.todobackend.todo.service.TodoServices;
    import lombok.AllArgsConstructor;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.PageRequest;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @CrossOrigin(origins = "http://localhost:3000")
    @RestController
    @AllArgsConstructor
    @RequestMapping("/api/todo")
    public class TodoController {



        private final TodoServices todoServices;
        @GetMapping
        public Page<ToDo> mainpage(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
            return todoServices.findAll(PageRequest.of(page, size));
        }
        @GetMapping("/{id}")
        public ToDo detailpage(@PathVariable Long id){
            return todoServices.findOne(id);
        }

        @PostMapping
        public ToDo write(@RequestBody WriteDto dto){
            return todoServices.write(dto);
        }

        @DeleteMapping("/{id}")
        public String delete(@PathVariable Long id){
            todoServices.delete(id);
            return "삭제 성공";
        }

        @PutMapping("/{id}")
        public ToDo config(@RequestBody WriteDto dto, @PathVariable Long id){

            return todoServices.config(dto, id);
        }
    }
