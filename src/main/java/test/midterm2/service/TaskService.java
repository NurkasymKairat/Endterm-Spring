package test.midterm2.service;


import test.midterm2.dto.TaskCreateDto;
import test.midterm2.dto.TaskResponseDto;
import test.midterm2.dto.TaskUpdateDto;

import java.util.List;

public interface TaskService {

    List<TaskResponseDto> getAll();

    TaskResponseDto getById(Long id);

    TaskResponseDto create(TaskCreateDto dto);

    TaskResponseDto update(Long id, TaskUpdateDto dto);

    void delete(Long id);


    TaskResponseDto addTagToTask(Long taskId, Long tagId);

    TaskResponseDto removeTagFromTask(Long taskId, Long tagId);
}
