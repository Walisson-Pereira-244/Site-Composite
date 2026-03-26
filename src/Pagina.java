public class Pagina  extends ComponentSite{

    private String conteudo;
    public Pagina(String conteudo, String url,String titulo){
        super(titulo,url);
        this.conteudo = conteudo;
    }
    @Override
    public void imprimir() {

        System.out.println(getTitulo());
        System.out.println(getUrl());
        System.out.println(conteudo);
    }
}
