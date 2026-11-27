package cobraClient;

import corbaBanque.*;

import javax.naming.Context;
import javax.naming.InitialContext;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            // a. Propriétés JNDI (jndi.properties)
            Context ctx = new InitialContext();

            // b. Référence de l'objet distant
            org.omg.CORBA.Object obj = (org.omg.CORBA.Object) ctx.lookup("BanqueService");

            // c. Narrow -> Stub
            IBanqueRemote stub = IBanqueRemoteHelper.narrow(obj);

            // d. Test de chaque méthode
            stub.creerCompte(new Compte(1, 1000f));
            stub.creerCompte(new Compte(2, 500f));
            System.out.println("Comptes créés");

            stub.verser(200f, 1);
            System.out.println("Après versement : solde(1) = " + stub.getCompte(1).solde);

            stub.retirer(100f, 1);
            System.out.println("Après retrait   : solde(1) = " + stub.getCompte(1).solde);

            Compte c = stub.getCompte(2);
            System.out.println("Compte " + c.code + " -> solde " + c.solde);

            System.out.println("Liste des comptes :");
            for (Compte cp : stub.getComptes()) {
                System.out.println("  Code " + cp.code + " | Solde " + cp.solde);
            }

            System.out.println("100 EUR = " + stub.conversion(100f) + " DT");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}