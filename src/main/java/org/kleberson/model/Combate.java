package org.kleberson.model;

import org.kleberson.interfaces.*;

public class Combate {
    private Personagem atacante;
    private Personagem defensor;
    private Arma arma;
    private Habilidade habilidade;
    private Magia magia;

    public Combate(Personagem atacante, Personagem defensor, Arma arma, Habilidade habilidade) {
        this.atacante = atacante;
        this.defensor = defensor;
        this.arma = arma;
        this.habilidade = habilidade;
    }

    public Combate(Personagem atacante, Personagem defensor, Magia magia) {
        this.atacante = atacante;
        this.defensor = defensor;
        this.magia = magia;
    }

    public int realizarAtaque () {
        int danoBase = atacante.atacar() + arma.calcularDano();
        if (habilidade.usarHabilidade (habilidade.getNome())){
            danoBase += habilidade.efeito();
            }
        return defensor.receberDano(danoBase);
    }

    public int realizarAtaqueMagico () {
        int dano = atacante.atacar();
        return defensor.receberDano(dano);
    }

    public String usarMagia (String tipo) {
        return magia.lancarMagia(tipo);
    }
}
