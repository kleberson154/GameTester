package org.kleberson.model;

import org.kleberson.interfaces.Atacante;
import org.kleberson.interfaces.Defensor;
import org.kleberson.interfaces.Magia;

public class Combate {
    private Atacante atacante;
    private Defensor defensor;
    private Magia magia;

    public Combate(Atacante atacante, Defensor defensor, Magia magia) {
        this.atacante = atacante;
        this.defensor = defensor;
        this.magia = magia;
    }

    public int realizarAtaque(){
        int dano = atacante.atacar();
        return defensor.defender(dano);
    }

    public String usarMagia(String tipo){
        return magia.lancarMagia(tipo);
    }
}
