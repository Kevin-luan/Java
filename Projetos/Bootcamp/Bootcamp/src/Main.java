import desafio.dominio.Bootcamp;
import desafio.dominio.Curso;
import desafio.dominio.Dev;
import desafio.dominio.Mentoria;

public class Main {

    public static void main(String[] args) {

        Curso curso1 = new Curso();
        curso1.setTitulo("Java");
        curso1.setDescricao("Conceitos da POO");
        curso1.setCargaHoraria(4);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria Java");
        mentoria1.setDescricao("Ajudar com a POO");

        System.out.println("==========================================");
        System.out.println("          CONTEÚDOS CRIADOS");
        System.out.println("==========================================");
        System.out.println(curso1);
        System.out.println(mentoria1);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java");
        bootcamp.setDescricao("Descrição do curso Java");

        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(mentoria1);

        Dev kevin = new Dev();
        kevin.increverBootcamp(bootcamp);

        System.out.println("\n==========================================");
        System.out.println("          DEV: KEVIN");
        System.out.println("==========================================");

        System.out.println("\n>>> Conteúdos Inscritos");
        System.out.println(kevin.getConteudoInscritos());

        kevin.progredir();

        System.out.println("\n>>> Conteúdos Concluídos");
        System.out.println(kevin.getConteudoConcluidos());

        System.out.println("\n>>> Conteúdos Restantes");
        System.out.println(kevin.getConteudoInscritos());

        System.out.println("\n==========================================");

        Bootcamp bootcamp2 = new Bootcamp();
        bootcamp2.setNome("C#");
        bootcamp2.setDescricao("Paradigma da POO");

        bootcamp2.getConteudos().add(curso1);
        bootcamp2.getConteudos().add(mentoria1);

        Dev luan = new Dev();
        luan.increverBootcamp(bootcamp2);

        System.out.println("\n==========================================");
        System.out.println("          DEV: LUAN");
        System.out.println("==========================================");

        System.out.println("\n>>> Conteúdos Inscritos");
        System.out.println(luan.getConteudoInscritos());

        luan.progredir();

        System.out.println("\n>>> Conteúdos Concluídos");
        System.out.println(luan.getConteudoConcluidos());

        System.out.println("\n>>> Conteúdos Restantes");
        System.out.println(luan.getConteudoInscritos());

        System.out.println("\n==========================================");
        System.out.println("           FIM DA EXECUÇÃO");
        System.out.println("==========================================");
    }
}