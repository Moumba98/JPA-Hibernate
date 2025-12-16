package DAO;

import java.util.List;
import java.util.Scanner;



public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		VoitureDao methodes = new VoitureDao();
		
		 Scanner scanner = new Scanner(System.in);
		 
		 int choix = 0;
		 
		 
		 while (choix!=6) {
			 
			 System.out.println("=== MENU GESTION De GARAGE DE VOITURE ===");
             System.out.println("1: Ajouter une VOITURE");
             System.out.println("2: Rechercher une Voiture par immatri");
             System.out.println("3: afficher toutes les voitures ");
             System.out.println("4: Modifier une voiture");
             System.out.println("5: Supprimer une Voiture");
             System.out.println("6: QUITTER Le garage");
             System.out.println("Ecrivez votre choix :");
			  
             choix = scanner.nextInt();
             scanner.nextLine();
             
             
             switch (choix) {
             
             case 1:
                 System.out.println("imamatriculation: ");
                 String immatri = scanner.nextLine();

                 System.out.println("marque : ");
                 String marque = scanner.nextLine();

                 System.out.println("model : ");
                 String model = scanner.nextLine();


                 System.out.println("etat: ");
                 String etat = scanner.nextLine();
                 
                 Voiture nouvelle= new Voiture(immatri ,marque,model,etat);
                 methodes.save(nouvelle);
            
                 System.out.println("Livre ajouté avec succès !" + nouvelle);
                 
                 break;
                 
             case 2:

            	    System.out.println("Immatriculation à rechercher :");
            	    String immatriculation = scanner.nextLine();

            	    Voiture trouver = methodes.findById(immatriculation);

            	    if (trouver != null) {
            	        System.out.println("Voiture trouvée : " + trouver);
            	    } else {
            	        System.out.println("Aucune voiture avec cette immatriculation");
            	    }

             break;

             
             
             case 3:

            	 List<Voiture> voitures = methodes.findAll();

            	 if (voitures == null || voitures.isEmpty()) {
            	     System.out.println("Aucune voiture disponible dans le garage.");
            	 } else {
            	     for (Voiture v : voitures) {
            	         System.out.println(v); // Assure-toi que la classe Voiture a un toString() bien défini
            	     }
            	 }
            	    break;
            
            	    
            	    

             case 4: 

            	    System.out.println("Immatriculation de la voiture à modifier :");
            	    String immatriUpdate = scanner.nextLine();

            	    Voiture vExistante = methodes.findById(immatriUpdate);

            	    if (vExistante == null) {
            	        System.out.println(" Voiture non trouvée.");
            	       
            	    }
            	    
            	    System.out.println("Nouvelle marque :");
            	    String nouvelleMarque = scanner.nextLine();

            	    System.out.println("Nouveau modèle :");
            	    String nouveauModele = scanner.nextLine();
            	    
            	    System.out.println("Nouveau Etat :");
            	    String nouveauEtat = scanner.nextLine();

            	    
            	    vExistante.setMarque(nouvelleMarque);
            	    vExistante.setModele(nouveauModele);
            	    vExistante.setEtat(nouveauEtat );

            	    methodes.update(vExistante);
                    
            	    System.out.println("Voiture mise à jour avec succès.");

              break;
            	   
              
             case 5: 

            	    System.out.println("Immatriculation de la voiture à supprimer :");
            	    String immatriDelete = scanner.nextLine();

            	    methodes.delete(immatriDelete);

            	    System.out.println("Suppression terminée .");

            	    break;
              
             case 6 :
 				
 				  System.out.println("vous avez quitter");
 				  scanner.close();
 			      return; 
 				  
 				
 			      default:; 
 			         System.out.println("le choix ne fais pas partie de la boucle");
 				 break;
                 
             }
			 
			 
		 }
		 
	
	}
	
	
	

}
