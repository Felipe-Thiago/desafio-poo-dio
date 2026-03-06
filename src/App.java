import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;
import java.time.LocalDate;

public class App {
    public static void main(String[] args){
        Curso curso1 = new Curso();
        curso1.setTitulo("curso java");
        curso1.setDescricao("descrição curso java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso js");
        curso2.setDescricao("descrição curso js");
        curso2.setCargaHoraria(4);

        // Conteudo conteudo = new Curso(); //polimorfismo - chamar um novo curso a partir de conteudo
        //tudo o que tem em conteúdo tem em curso, mas nem tudo em curso tem em conteúdo

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("mentoria de java");
        mentoria.setDescricao("descrição mentoria java");
        mentoria.setData(LocalDate.now());


        // System.out.println(curso1);
        // System.out.println(curso2);

        // System.out.println(mentoria);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setName("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devFelipe = new Dev();
        devFelipe.setNome("Felipe");
        devFelipe.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos de " + devFelipe.getNome() + ": " + devFelipe.getConteudosInscritos());
        devFelipe.progredir();
        devFelipe.progredir();
        System.out.println();
        System.out.println("Progredindo...");
        System.out.println("Conteúdos Inscritos de " + devFelipe.getNome() + ": " + devFelipe.getConteudosInscritos());
        System.out.println("Conteúdos Concluídos de " + devFelipe.getNome() + ": " + devFelipe.getConteudosConcluidos());
        System.out.println("\nXP: " + devFelipe.calcularXp());
        
        System.out.println("----------------------------------------");
        
        Dev devThiago = new Dev();
        devThiago.setNome("Thiago");
        devThiago.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos de " + devThiago.getNome() + ": " + devThiago.getConteudosInscritos());
        devThiago.progredir();
        devThiago.progredir();
        devThiago.progredir();
        System.out.println();
        System.out.println("Progredindo...");
        System.out.println("Conteúdos Inscritos de " + devThiago.getNome() + ": " + devThiago.getConteudosInscritos());
        System.out.println("Conteúdos Concluídos de " + devThiago.getNome() + ": " + devThiago.getConteudosConcluidos());
        System.out.println("\nXP: " + devThiago.calcularXp());



        // Conteudo conteudo = new Conteudo(); //não pode ser feito por ser abstrato (serve para ser classe-mãe)
    }
}
