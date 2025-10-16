package aplicacao;

import dados.CatalogoDoadores;

public class ACMEDonations {
    private CatalogoDoadores catalogoDoadores;
    public ACMEDonations(){
        catalogoDoadores = new CatalogoDoadores();
    }

    public void executar(){
        passo1();
    }

    private void passo1(){
        catalogoDoadores.lerArquivos();
    }
}
