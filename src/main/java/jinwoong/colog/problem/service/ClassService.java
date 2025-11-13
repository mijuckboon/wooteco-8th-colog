package jinwoong.colog.problem.service;

import jinwoong.colog.problem.domain.aggregate.Class;
import jinwoong.colog.problem.domain.repository.ClassRepository;
import jinwoong.colog.problem.presentation.dto.response.ClassListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassService {

    ClassRepository classRepository;

    public ClassListResponse getAllClasses() {
        List<Class> classes = classRepository.findAll();

        return ClassListResponse.builder()
                .classes(List.copyOf(classes))
                .build();
    }
}
