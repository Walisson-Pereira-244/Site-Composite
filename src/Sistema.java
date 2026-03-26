import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Sistema {
    public static void main(String[] args) {

// Cria páginas simples (folhas)
        Pagina pagina1 = new Pagina("Bem-vindo ao site", "/home", "Home");
        Pagina pagina2 = new Pagina("Sobre nós", "/sobre", "Sobre");
        Pagina pagina3 = new Pagina("Contato", "/contato", "Contato");

        // Cria um Postagem (composto) que agrupa algumas páginas
        List<ComponentSite> listaSubSites = new ArrayList<>();
        listaSubSites.add(pagina2);
        listaSubSites.add(pagina3);
        Postagem postagem1 = new Postagem("Grupo Sobre & Contato", "/grupo", listaSubSites);

        // Cria o site raiz e adiciona páginas e o grupo
        List<ComponentSite> listaRaiz = new ArrayList<>();
        listaRaiz.add(pagina1);
        listaRaiz.add(postagem1);
        Postagem site = new Postagem("Site Principal", "/principal", listaRaiz);

        // Imprime toda a hierarquia
        site.imprimir();
        }
    }
