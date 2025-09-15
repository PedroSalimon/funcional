package Exec_03;

import exercicio02.Empregado;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class main {
    public static void main(String[] args) {
        List<Produto> lista = new ArrayList<>();
        lista.add(new Produto("Suco", 5, "bebida"));
        lista.add(new Produto("Leite", 6, "bebida"));
        lista.add(new Produto("Carne", 12, "acougue"));
        lista.add(new Produto("Bolacha", 4, "Cacareco"));
        lista.add(new Produto("Pilha", 21, "Eletronico"));
        Predicate<Produto> filtro = produto -> produto.preco()
                >= 5 && produto.categoria().equalsIgnoreCase("Eletronico");
        lista.stream().filter(filtro).map(p -> new Produto(p.nome(),
                p.preco()*0.9,
                p.categoria()))
                .forEach(System.out::println);

    }
}
