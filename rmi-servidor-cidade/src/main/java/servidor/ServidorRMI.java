package servidor;

import rmi.CidadeManager;
import rmi.ICidadeManager;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ServidorRMI{

    public static void main(String[] args) throws RemoteException, AlreadyBoundException {
        ICidadeManager cidadeManager = new CidadeManager();


        Registry registro = LocateRegistry.createRegistry(2000);

        registro.rebind("rmi://localhost:2000/cidades", cidadeManager);

        System.out.println("Servidor RMI iniciado!");
    }
}
