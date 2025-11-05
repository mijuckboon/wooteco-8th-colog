package jinwoong.colog.solution.presentation.controller;

import jinwoong.colog.solution.service.SolutionCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/solutions")
public class SolutionCodeController {

    private final SolutionCodeService solutionCodeService;



}
