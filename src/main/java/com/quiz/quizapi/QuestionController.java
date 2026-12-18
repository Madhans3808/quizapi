package com.quiz.quizapi;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
public class QuestionController {

        private List<Question> questions = new ArrayList<>();

        public QuestionController() {
                questions.add(new Question(1, "Which keyword creates an object?",
                                new String[] { "make", "new", "create" }, "new"));
                questions.add(new Question(2, "Which type stores true or false?",
                                new String[] { "int", "String", "boolean" }, "boolean"));
                questions.add(new Question(3, "Which HTTP method is used to read data from a server?",
                                new String[] { "GET", "POST", "DELETE" }, "GET"));

                questions.add(
                                new Question(4, "Which status code means Not Found?",
                                                new String[] { "200", "404", "500" }, "404"));

                questions.add(new Question(
                                5, "What does JSON stand for?", new String[] { "JavaScript Object Notation",
                                                "Java Standard O   bject Naming", "Joined Server Output Network" },
                                "JavaScript Object Notation"));

                questions.add(new Question(6, "Which keyword makes one class inherit from another?",
                                new String[] { "implements", "extends", "inherits" }, "extends"));

                questions.add(new Question(7, "Which collection does not allow duplicate elements?",
                                new String[] { "ArrayList", "HashSet", "LinkedList" }, "HashSet"));

                questions.add(new Question(8, "Which annotation marks a class as a REST controller in Spring Boot?",
                                new String[] { "@RestController", "@Entity", "@Service" }, "@RestController"));

                questions.add(new Question(9, "What is the index of the first element in an array?",
                                new String[] { "0", "1", "-1" }, "0"));

                questions.add(new Question(10, "Which keyword stops a loop immediately?",
                                new String[] { "continue", "break", "stop" }, "break"));

        }

        @GetMapping("/questions")
        public List<Question> getQuestions() {
                return questions;
        }

        @GetMapping("/questions/{id}")
        public Question getQuestion(@PathVariable int id) {
                for (Question q : questions) {
                        if (q.getId() == id) {
                                return q;
                        }
                }
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found");
        }

        @PostMapping("/submit")
        public Result submit(@RequestBody Map<Integer, String> answers) {
                int score = 0;
                for (Question q : questions) {
                        String given = answers.get(q.getId());
                        if (given != null && q.isCorrect(given)) {
                                score++;
                        }
                }
                return new Result(score, questions.size());
        }

        @PostMapping("/questions")
        @ResponseStatus(HttpStatus.CREATED)
        public Question addQuestion(@RequestBody NewQuestion request) {
                if (request.getText() == null || request.getText().isEmpty() || request.getOptions() == null
                                || request.getCorrectAnswer() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Text and options are required");
                }
                int id = questions.size() + 1;
                Question saved = new Question(id,
                                request.getText(),
                                request.getOptions(),
                                request.getCorrectAnswer());
                questions.add(saved);
                return saved;

        }

        @DeleteMapping("/questions/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void deleteQuestion(@PathVariable int id) {
                boolean removed = questions.removeIf(q -> q.getId() == id);
                if (!removed) {
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found");
                }
        }

        @PutMapping("/questions/{id}")
        public Question updatenewchange(@PathVariable int id, @RequestBody NewQuestion request) {
                if (request.getText() == null || request.getText().isEmpty() || request.getOptions() == null
                                || request.getCorrectAnswer() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Text and options are required");
                }
                for (int i = 0; i < questions.size(); i++) {
                        Question current = questions.get(i);
                        if (current.getId() == id) {
                                Question updated = new Question(current.getId(), request.getText(),
                                                request.getOptions(), request.getCorrectAnswer());
                                questions.set(i, updated);
                                return updated;
                        }
                }
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found");
        }

        @PatchMapping("/questions/{id}")
        public Question patchQuestion(@PathVariable int id, @RequestBody NewQuestion request) {
                for (int i = 0; i < questions.size(); i++) {
                        Question current = questions.get(i);
                        if (current.getId() == id) {
                                String text = (request.getText() != null)
                                                ? request.getText()
                                                : current.getText();
                                String[] options = (request.getOptions() != null)
                                                ? request.getOptions()
                                                : current.getOptions();
                                String correctAnswer = (request.getCorrectAnswer() != null)
                                                ? request.getCorrectAnswer()
                                                : current.answerforUpdate();

                                Question updated = new Question(current.getId(), text, options, correctAnswer);
                                questions.set(i, updated);
                                return updated;
                        }
                }
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found");
        }
}
