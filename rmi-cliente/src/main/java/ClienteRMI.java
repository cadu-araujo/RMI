import rmi.ICalculadora;

import java.rmi.NotBoundException;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClienteRMI {

    public static void main(String[] args) throws RemoteException, NotBoundException {
        Registry registro = LocateRegistry.getRegistry(2000);

        String[] listaCatalogo = registro.list();

        for (String item:listaCatalogo){
            System.out.println(item);
        }

        ICalculadora calculadora = (ICalculadora) registro.lookup("rmi://localhost:2000/calculadora");

        double total =  calculadora.somar(5, 2);
        System.out.println(total);

        calculadora.multiplica(5, 2);

    }
}
