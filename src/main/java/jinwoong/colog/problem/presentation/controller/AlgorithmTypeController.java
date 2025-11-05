package jinwoong.colog.problem.presentation.controller;

import jinwoong.colog.problem.service.AlgorithmTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/algorithm-types")
public class AlgorithmTypeController {

    private final AlgorithmTypeService algorithmTypeService;



}
