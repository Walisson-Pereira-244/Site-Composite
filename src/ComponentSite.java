public abstract class ComponentSite {
    private String titulo;

    private String url;
    public ComponentSite(String titulo, String url) {
        this.titulo = titulo;
        this.url = url;
    }

    public String getTitulo() {return this.titulo;}
    public String getUrl() {return this.url;}
    public abstract void imprimir();

}
