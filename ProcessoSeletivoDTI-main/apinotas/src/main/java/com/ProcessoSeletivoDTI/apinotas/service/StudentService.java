package com.ProcessoSeletivoDTI.apinotas.service;

import com.ProcessoSeletivoDTI.apinotas.model.Student;
import com.ProcessoSeletivoDTI.apinotas.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.DoubleStream;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository studentRepository) {
        this.repository = studentRepository;
    }

    public List<Student> returnALL() {
        return repository.findAll();
    }

    public Optional<Student> returnById(Long id){
        return repository.findById(id);
    }

    public Student saveStudent(Student student){
        return repository.save(student);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    /*calcula média por aluno*/
    public List<Student> averagePerStudent(List<Student> students) {
        return students.stream()
                .map(s -> {
                    double avg = DoubleStream.of(
                            s.getDiscipline1(), s.getDiscipline2(), s.getDiscipline3(), s.getDiscipline4(), s.getDiscipline5()
                    ).average().orElse(0.0);
                    s.setAverage(avg);
                    return s;
                })
                .toList();

    }

    /*calcula a média da turma por disciplina*/
    public Map<String, Double> averagePerDiscipline(List<Student> students) {
        double discipline1 = students.stream().mapToDouble(Student::getDiscipline1).average().orElse(0);
        double discipline2 = students.stream().mapToDouble(Student::getDiscipline2).average().orElse(0);
        double discipline3 = students.stream().mapToDouble(Student::getDiscipline3).average().orElse(0);
        double discipline4 = students.stream().mapToDouble(Student::getDiscipline4).average().orElse(0);
        double discipline5 = students.stream().mapToDouble(Student::getDiscipline5).average().orElse(0);

        return Map.of(
                "Discipline 1", discipline1,
                "Discipline 2", discipline2,
                "Discipline 3", discipline3,
                "Discipline 4", discipline4,
                "Discipline 5", discipline5
        );
    }

    /* lista alunos com média acima da média da turma*/
    public List<String> studentsAboveClassAverage() {

        List<Student> students = repository.findAll();
        List<Student> withAverage = averagePerStudent(students);

        /*calcula média geral da turma em todas as disciplinas*/
        double classAverage = withAverage.stream()
                .mapToDouble(Student::getAverage)
                .average()
                .orElse(0.0);

        /*filtra alunos acima da média*/
        return withAverage.stream()
                .filter(s -> s.getAverage() > classAverage)
                .map(Student::getName)
                .toList();
    }

    /*retorna lista de alunos com frequência abaixo de 75*/
    public List<String> underFrequency() {

        List<Student> students = repository.findAll();

        return students.stream()
                .filter(s -> s.getFrequency() < 75.0)
                .map(Student::getName)
                .toList();
    }


    /*criação do dashboard para retornar varias listas no msm endpoint*/
    public Map<String, Object> dashboard() {


        List<Student> students = repository.findAll();
        List<Student> perStudent = averagePerStudent(students);

        Map<String, Double> perSubject = averagePerDiscipline(students);

        List<String> aboveAverage = studentsAboveClassAverage();

        List<String> underFrequencyList = underFrequency();


        Map<String, Object> response = new HashMap<>();

        response.put("Students: ", perStudent);
        response.put("Class average by discipline", perSubject);
        response.put("Students above average", aboveAverage);
        response.put("Students below 75% frequency", underFrequencyList);

        return response;
    }
}