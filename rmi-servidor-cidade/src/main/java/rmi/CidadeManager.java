package rmi;

import model.Cidade;
import model.Estado;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class CidadeManager extends UnicastRemoteObject implements ICidadeManager{

    private List<Cidade> cidades = new ArrayList<>();


    public CidadeManager() throws RemoteException {
        super();
        carregarCidades();
    }

    public void carregarCidades(){
        Estado estado1 = new Estado("Amazonas", "AM");
        Estado estado2 = new Estado("Bahia", "BA");
        cidades.add(new Cidade(estado1, "Manaus"));
        cidades.add(new Cidade(estado1, "Tefé"));
        cidades.add(new Cidade(estado1, "Coari"));
        cidades.add(new Cidade(estado2, "Xique-xique"));
        cidades.add(new Cidade(estado2, "Salvador"));
    }


    @Override
    public List<Cidade> getCidades() {
        return cidades;
    }

    @Override
    public List<Cidade> getCidades(String sigla) throws RemoteException {
        ArrayList<Cidade> outras = new ArrayList<>();
        for (Cidade cidade:cidades){
            if(cidade.getEstado().getSigla().equals(sigla)){
                    outras.add(cidade);
            }
        }
        return outras;
    }
}
