package ca.hryshyn.bugtracker.controller;

import ca.hryshyn.bugtracker.model.BugCreateDTO;
import ca.hryshyn.bugtracker.model.BugDto;
import ca.hryshyn.bugtracker.service.BugTrackingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/track/bugs")
@RequiredArgsConstructor
public class BugTrackingController {

  private final BugTrackingService bugTrackingService;

  @PostMapping("/submit")
  @ResponseBody
  public ResponseEntity<Map<String, String>> submitBug(@Valid @ModelAttribute @NotNull BugCreateDTO bugCreateDTO, BindingResult bindingResult) {

    if (bindingResult.hasErrors()) {
      Map<String, String> errors = new HashMap<>();
      bindingResult.getFieldErrors().forEach(error ->
          errors.put(error.getField(), error.getDefaultMessage())
      );

      return ResponseEntity.badRequest().body(errors);
    }

    bugTrackingService.submit(bugCreateDTO);

    return ResponseEntity.ok().body(Map.of("message", "Bug submitted successfully"));
  }

  @GetMapping("/form")
  public String showForm(Model model) {

    model.addAttribute("bugCreateDTO", new BugCreateDTO());
    model.addAttribute("severities", bugTrackingService.findSeverities());

    return "submit-bug";
  }

  @GetMapping
  @ResponseBody
  public List<BugDto> displayAll() {
    return bugTrackingService.findAllBugDtos();
  }

}
