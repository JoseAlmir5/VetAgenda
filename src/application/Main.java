package application;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import model.Animal;
import model.Consulta;
import model.StatusConsulta;
import model.Tutor;
import model.Veterinario;
import java.time.LocalDateTime;


public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //DATA E HORA:
        //format() transforma a representação do LocalDateTime em texto formatado
        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        List<Tutor> listTutor = new ArrayList<>();
        List<Animal> listAnimal = new ArrayList<>();

        System.out.println("Deseja fazer um novo cadastro? (Sim/Não)");
        String pergunta = sc.nextLine();
        while (pergunta.equalsIgnoreCase("sim")) {

            //CADASTRO TUTOR:
            System.out.println("--Cadastro do Tutor--");

            System.out.println("Nome completo: ");
            String nomeTutor = sc.nextLine();
            System.out.println("CPF: ");
            String cpfTutor = sc.nextLine();
            System.out.println("Telefone: ");
            String telefoneTutor = sc.nextLine();
            System.out.println("Email: ");
            String emailTutor = sc.nextLine();

            //Armazenar na lista os dados do usuario
            listTutor.add(new Tutor(listTutor.size() + 1, nomeTutor, cpfTutor, telefoneTutor, emailTutor));

            System.out.println("Deseja fazer um novo cadastro? (Sim/Não)");
            pergunta = sc.nextLine();
        }

        System.out.println();

        //Mostrar tutores que foram cadastrados na lista
        System.out.println("Tutores cadastrados: \n");
        for (Tutor tutor : listTutor) {
            System.out.println(tutor);
        }

        //Declarei uma varivel com null para ja entrar dentro do while
        Tutor cpfTutorEncontrado = null;

        while (cpfTutorEncontrado == null) {

            System.out.println("Consulte o CPF do tutor: ");
            String consultarCPF = sc.nextLine();

            //Busca o tutor pelo CPF informado
            cpfTutorEncontrado = listTutor.stream()
            .filter(x -> x.getCpf().equals(consultarCPF))
            .findFirst()
            .orElse(null);

            if (cpfTutorEncontrado == null) {
                System.out.println("CPF não identificado! Tente novamente...");
            }
        }

        System.out.println();
        System.out.println("Tutor encontrado: ");
        System.out.println(cpfTutorEncontrado);


        System.out.println();
        //CADASTRO ANIMAL:

        String perguntaAnimal;
        do {
            System.out.println("--Cadastro do animal--");

            System.out.println("Nome do animal: ");
            String nomeAnimal = sc.nextLine();
            System.out.println("Espécie: ");
            String especieAnimal = sc.nextLine();
            System.out.println("Raça: ");
            String racaAnimal = sc.nextLine();
            System.out.println("Idade do animal: ");
            int idadeAnimal = sc.nextInt();
            sc.nextLine();

            listAnimal.add(new Animal(listAnimal.size() + 1, nomeAnimal, especieAnimal, racaAnimal, idadeAnimal, cpfTutorEncontrado));

            System.out.println("Deseja cadastrar outro animal? (Sim/Não)");
            perguntaAnimal = sc.nextLine();

        } while (perguntaAnimal.equalsIgnoreCase("sim"));

        System.out.println("Cadastro feito com sucesso!");
        System.out.println();

        for (Animal animal : listAnimal) {
            System.out.println(animal);
        }


        //DADOS DO VETERINARIO
        System.out.println();
        System.out.println("--Dados do Veterinario--");

        System.out.println("Nome Veterinario(a): ");
        String nomeVeterinario = sc.nextLine();
        System.out.println("CRMV: ");
        String crmvVeterinario = sc.nextLine();
        System.out.println("Especialidade: ");
        String especialidadeVeterinario = sc.nextLine();
        System.out.println("Telefone: ");
        String telefoneVeterinario = sc.nextLine();
        System.out.println("Email: ");
        String emailVeterinario = sc.nextLine();

        Veterinario veterinario = new Veterinario(1, nomeVeterinario, crmvVeterinario, especialidadeVeterinario, telefoneVeterinario, emailVeterinario);

        System.out.println();

//        //DADOS CONSULTA:
//        System.out.println("--Informe os dados da consulta--");
//
//        System.out.println("Data e horário: (dd/mm/ano hora/minuto)");
//        String data = sc.nextLine();
//        //parse() Converte a data informada pelo usuário em LocalDateTime
//        LocalDateTime dataHora = LocalDateTime.parse(data, fmt1);
//
//        System.out.println("Observação: ");
//        String observacao = sc.nextLine();
//
//        System.out.println("Status: (Agendada, Confirmada, Pendente ou Cancelada)? ");
//        String statusTexto = sc.nextLine();
//        StatusConsulta status = StatusConsulta.valueOf(statusTexto.toUpperCase());
//
//
//        Consulta consulta = new Consulta(1, dataHora, observacao, status, animal, veterinario);
//
//        System.out.println(consulta);


        sc.close();
    }
}
