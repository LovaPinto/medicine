package Controller;

import com.lovapinto.Autowired;
import com.lovapinto.MyController;
import com.lovapinto.MyRequestParam;
import com.lovapinto.UrlMapping;
import com.lovapinto.WebApi;
import Dto.Personne;
import Dto.Role;
import Repository.PersonneRepository;
import java.sql.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@MyController
@WebApi
public class PersonneController {
    @Autowired
    private PersonneRepository personneRepository;

    @UrlMapping("/personne/all")
    public List<Personne> findAll() {
        return personneRepository.findAll();
    }

    @UrlMapping("/personne")
    public List<Personne> getPersonneById(@MyRequestParam("id") int id) {
        return personneRepository.findById(id);
    }

    @UrlMapping(path = "/personne/insert", method = "POST")
    public Personne insert(
            @MyRequestParam("nom") String nom,
            @MyRequestParam("prenom") String prenom,
            @MyRequestParam("date_naissance") String dateNaissance,
            @MyRequestParam("sexe") String sexe,
            @MyRequestParam("mdp") String mdp,
            @MyRequestParam("email") String email,
            @MyRequestParam("telephone") String telephone,
            @MyRequestParam("id_role") int idRole) {
        return personneRepository.insert(buildPersonne(0, nom, prenom, dateNaissance, sexe,
                mdp, email, telephone, idRole));
    }

    @UrlMapping(path = "/personne/update", method = "POST")
    public Map<String, Object> update(
            @MyRequestParam("id") int id,
            @MyRequestParam("nom") String nom,
            @MyRequestParam("prenom") String prenom,
            @MyRequestParam("date_naissance") String dateNaissance,
            @MyRequestParam("sexe") String sexe,
            @MyRequestParam("mdp") String mdp,
            @MyRequestParam("email") String email,
            @MyRequestParam("telephone") String telephone,
            @MyRequestParam("id_role") int idRole) {
        int rows = personneRepository.update(buildPersonne(id, nom, prenom, dateNaissance, sexe,
                mdp, email, telephone, idRole));
        return message("update", rows);
    }

    @UrlMapping(path = "/personne/delete", method = "POST")
    public Map<String, Object> delete(@MyRequestParam("id") int id) {
        return message("delete", personneRepository.delete(id));
    }

    private Personne buildPersonne(int id, String nom, String prenom, String dateNaissance,
            String sexe, String mdp, String email, String telephone, int idRole) {
        Personne personne = new Personne();
        personne.setId(id);
        personne.setNom(nom);
        personne.setPrenom(prenom);
        personne.setDateNaissance(Date.valueOf(dateNaissance));
        personne.setSexe(sexe);
        personne.setMdp(mdp);
        personne.setEmail(email);
        personne.setTelephone(telephone);
        Role role = new Role();
        role.setId(idRole);
        personne.setRole(role);
        return personne;
    }

    private Map<String, Object> message(String action, int rows) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("action", action);
        result.put("rows", rows);
        return result;
    }
}
