package rmi;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClienteRMI {

    public static void main(String[] args) throws RemoteException, NotBoundException  {
        Registry registro = LocateRegistry.getRegistry(2000);

        String[] listaCatalogo = registro.list();

        for (String item:listaCatalogo){
            System.out.println(item);
        }

        ICidadeManager cidade = (ICidadeManager) registro.lookup("rmi://localhost:2000/cidades");

        System.out.println(cidade.getCidades());

        System.out.println(cidade.getCidades("BA"));
    }
}
