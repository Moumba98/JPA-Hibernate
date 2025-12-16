package DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class VoitureDao {

	
	
    private static final String PERSISTENCE_UNIT_NAME = "PU"; 

    private final EntityManagerFactory emf = 
        Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
    
    
    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    
    
    public Voiture save(Voiture voiture) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        
        try {
            em.persist(voiture); 
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
        return voiture;
    }
    
    
    /// afficher toutes les voiture
    
    public List<Voiture> findAll() {
        EntityManager em = getEntityManager();
        List<Voiture> voitures = null;
        
        try {
            
            Query query = em.createQuery("SELECT v FROM Voiture v");
                    
            voitures = query.getResultList();
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return voitures;
    }
    
    
    
    
    
    // get by id
    
    public Voiture findById(String immatri) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Voiture.class, immatri); 
        } finally {
            em.close();
        }
    }

    
    /// mise a jour
   
    public Voiture update(Voiture voiture) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        Voiture updatedVoiture = null;
       
        try {
            // merge met à jour l'objet détaché dans la base de données
            updatedVoiture = em.merge(voiture);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
        return updatedVoiture;
    }
    
   
    // suppression
    public void delete(String immatri) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        
        try {
            // 1. Lire l'objet (l'objet doit être MANAGED pour être supprimé)
            Voiture voiture = em.find(Voiture.class, immatri); 
            
            if (voiture != null) {
                em.remove(voiture); 
                em.getTransaction().commit(); 
            } else {
                em.getTransaction().rollback();
                
                System.out.println("Voiture non trouvée: " + immatri);
            }
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    
    // Méthode à appeler à la fin pour libérer les ressources
    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
	
	
}
