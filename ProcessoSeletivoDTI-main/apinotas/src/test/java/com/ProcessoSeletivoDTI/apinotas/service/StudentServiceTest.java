package com.ProcessoSeletivoDTI.apinotas.service;

import com.ProcessoSeletivoDTI.apinotas.model.Student;
import com.ProcessoSeletivoDTI.apinotas.repository.StudentRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StudentServiceTest {


    @Nested
    @ExtendWith(MockitoExtension.class)
    class studentServiceTest {

        @Mock
        private StudentRepository repository;

        @InjectMocks
        private StudentService service;

        private Student student(String name, double d1, double d2, double d3, double d4, double d5) {
            Student s = new Student();
            s.setName(name);
            s.setDiscipline1(d1);
            s.setDiscipline2(d2);
            s.setDiscipline3(d3);
            s.setDiscipline4(d4);
            s.setDiscipline5(d5);
            return s;
        }

        @Test /*deve retornar todos os alunos da db*/
        void returnALL_test() {
            when(repository.findAll())
                    .thenReturn(List.of(student("João", 1, 1, 1, 1, 1)));

            List<Student> result = service.returnALL();

            assertEquals(1, result.size());
            assertEquals("João", result.get(0).getName());
            verify(repository).findAll();
        }

        @Test /*deve calcular a média do aluno*/
        void averagePerStudent_test() {
            Student s = student("Maria", 10, 10, 10, 10, 10);

            List<Student> result = service.averagePerStudent(List.of(s));

            assertEquals(10.0, result.get(0).getAverage(), 0.001);
        }

        @Test /*deve calcular a média por disciplina*/
        void averagePerDiscipline_test() {
            Student a = student("A", 5, 0, 10, 5, 10);
            Student b = student("B", 5, 10, 0, 5, 0);

            Map<String, Double> result =
                    service.averagePerDiscipline(List.of(a, b));

            assertEquals(5.0, result.get("Discipline 1"), 0.001);
            assertEquals(5.0, result.get("Discipline 2"), 0.001);
            assertEquals(5.0, result.get("Discipline 3"), 0.001);
            assertEquals(5.0, result.get("Discipline 4"), 0.001);
            assertEquals(5.0, result.get("Discipline 5"), 0.001);
        }
    }

}
