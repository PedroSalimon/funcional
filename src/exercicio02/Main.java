package exercicio02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Empregado> lista = new ArrayList<>();
        lista.add(new Empregado("D", 15000, 15));
        lista.add(new Empregado("C", 2000, 5));
        lista.add(new Empregado("A", 200000, 1));

        Predicate <Empregado> filtro = empregado -> empregado.anosExperiencia()
                >= 5;

//        lista.stream().map(e -> new Empregado(e.nome(),
//                e.salario() * (filtro.test(e) ? 1.20 : 1.10),
//                e.anosExperiencia()))
//                .sorted(Comparator.comparing(Empregado::nome))
//                .forEach(System.out::println);

        List<Empregado> aux = lista.stream().map(e -> new Empregado(e.nome(),
                        e.salario() * (filtro.test(e) ? 1.20 : 1.10),
                        e.anosExperiencia()))
                .sorted(Comparator.comparing(Empregado::nome))
                .toList();
        aux.forEach(System.out::println);
    }
}
