package br.com.zedaniel.exercicioscolecoes.principal;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    public void exibeExercicios(){
        List<String> listaFuncionarios = List.of("João", "Maria", "Vitor", "Ana");
        System.out.println("Lista de funcionários: " + listaFuncionarios);

        System.out.println("---------------------------");

        List<String> estudantesInicial = new ArrayList<>();
        estudantesInicial.add("Joana");
        estudantesInicial.add("Lucas");
        estudantesInicial.add("Pedro");
        estudantesInicial.add("Antônio");
        System.out.println("Lista inicial: "+estudantesInicial);
        estudantesInicial.remove(2);
        System.out.println("Lista após exclusão de Pedro: "+estudantesInicial);

        System.out.println("----------------------------");

        List<String> funcionarios = new ArrayList<>();
        funcionarios.add("João");
        funcionarios.add("Maria");
        funcionarios.add("Ana");
        funcionarios.add("Pedro");
        funcionarios.add("Antônio");

        System.out.println("A segunda pessoa da lista é: " + funcionarios.get(1));
        System.out.println("Total de funcionários: " + funcionarios.size());

        System.out.println("------------------");

        List<String> eventos = new ArrayList<>();
        eventos.add("IA Conference Brasil");
        eventos.add("AI Summit");
        eventos.add("DevFest");
        eventos.add("Cloud Expo");
        eventos.add("IA Conference Brasil");
        eventos.add("DevFest");

        Set<String> eventosSet = new HashSet<>(eventos);
        System.out.println("Lista de eventos: " + eventosSet);

        System.out.println("---------------");

        Map<Integer, String> mapClientes = new HashMap<>();
        mapClientes.put(2, "Marcos");
        mapClientes.put(1, "Irineu");
        mapClientes.put(3, "Messi");
        System.out.println("O nome do cliente com ID 2 é: "+mapClientes.get(2));
        System.out.println("--------------------------");

        Map<Integer, String> clientes = new HashMap<>();
        clientes.put(1, "Maria");
        clientes.put(2, "Marcos");
        clientes.put(3, "Ana");
        clientes.put(4, "Joana");
        clientes.put(5, "Karen");
        int chaveBusca = 7;
        if(clientes.containsKey(chaveBusca)){
            System.out.println("O nome do cliente com ID 5 é: " + clientes.get(chaveBusca));
        }else{
            System.out.println("Cliente com ID " + chaveBusca + " não encontrado.");
        }

        System.out.println("--------------------");

        List<String> funcionariosCaracteres = List.of("Ana", "Bruno", "Carlos",
                "Amanda", "Alice", "Daniel", "Caroline");

        int qtdCaracteres = 5;
        List<String> caracteresFiltrados = funcionariosCaracteres.stream()
                .filter(f -> f.length() <= qtdCaracteres)
                .collect(Collectors.toList());

        System.out.println(caracteresFiltrados);

        System.out.println("----------------------");

        List<Integer> numeros = List.of(2, 3, 5, 7, 11);
        List<Integer> numerosQuadrados = numeros.stream()
                .map(n -> n*n)
                .collect(Collectors.toList());

        System.out.println("Números originais: "+numeros);
        System.out.println("Quadrados dos números: "+numerosQuadrados);
        System.out.println("--------------------");

        List<Double> precosProdutos = List.of(29.99, 49.50, 15.75, 99.99);
        Double valorTotal = precosProdutos.stream()
                .reduce(0.0,Double::sum);
        Double valorTotalComImposto = valorTotal + valorTotal * 0.08;
        System.out.println("Valor total antes do imposto: " + String.format("%.2f",valorTotal));
        System.out.println("Valor total com imposto de 8%: " + String.format("%.2f",valorTotalComImposto));

        System.out.println("--------------------");

        List<Double> notas = List.of(7.5, 8.0, 6.5, 9.0, 10.0);
        Double somaNotas = notas.stream()
                .reduce(0.0, Double::sum);
        double media = somaNotas / notas.size();
        Optional<Double> maiorNota = notas.stream().max(Double::compare);
        Optional<Double> menorNota = notas.stream().min(Double::compare);

        System.out.println("A média das notas é: " + media);
        System.out.println("A menor nota foi: " + menorNota.get());
        System.out.println("A maior nota foi: " + maiorNota.get());




    }
}
