package com.miagem2.bourse.bourserest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/titres")
public class TitreRest {

    private ServiceTitre serviceTitre;

    public TitreRest(ServiceTitre serviceTitre) {
        this.serviceTitre = serviceTitre;
    }

    @GetMapping()
    public String toto() {
        String toto = this.serviceTitre.envoyer("muf");
        return toto;
    }
}
