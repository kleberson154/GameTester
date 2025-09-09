package org.kleberson.interfaces;

public interface Personagem {
    int atacar();
    int receberDano(int dano) ;
    boolean usarHabilidade(String nomeHabilidade);
}
