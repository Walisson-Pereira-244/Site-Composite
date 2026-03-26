import java.util.List;

public class Postagem extends ComponentSite {
    private List<ComponentSite> sites;

    public Postagem(String titulo, String url, List<ComponentSite> sites) {
        super(titulo, url);
        this.sites = sites;

    }
    public void addSite(ComponentSite site) {sites.add(site);}

    public void removeSite(ComponentSite site) {sites.remove(site);}

    public ComponentSite getSite(int i) {return sites.get(i);}

    @Override
    public void imprimir() {

        for (ComponentSite site : sites) {
            site.imprimir();
        }
    }
}
