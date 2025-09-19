
package aula1809;

public class Aula1809 {

    public static void main(String[] args) {
        
        Cliente c1 = new Cliente();
        c1.setId(1);
        c1.setNome("João");
        
//        System.out.println(c1.getNome());
        
        Endereco end1 = new Endereco();
        end1.setRua("Rua Moraes Barros");
        end1.setNumero("252");
        end1.setCidade("Piracicaba");
        
        c1.setEnd(end1);
//        System.out.println(c1.getEnd().getRua());
        
        Livro L1 = new Livro();
        L1.setTitulo("Crime e castigo");
        L1.setAno_pub(1866);
        
        Autor a1 = new Autor();
        a1.setId(1);
        a1.setNome("Dostoiévski");
        L1.setAutor(a1);
        
        Genero g1 = new Genero();
        
        g1.setNome("Romance");
        g1.setDesc("Um rapaz retraido e orgulhoso se sente esmagado pela pobreza.");
        L1.setGenero(g1);
        
        L1.imprimirInfos();
        
    }
    
}
