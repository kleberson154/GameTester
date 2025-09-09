import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.kleberson.interfaces.*;
import org.kleberson.model.Combate;

import static org.easymock.EasyMock.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CombateTeste {
    Personagem atacante = EasyMock.createMock(Personagem.class);
    Personagem defensor = EasyMock.createMock(Personagem.class);
    Magia magia = EasyMock.createMock(Magia.class);
    Arma arma = EasyMock.createMock(Arma.class);
    Habilidade habilidade = EasyMock.createMock(Habilidade.class);

    @Test
    public void testeAtaqueComArmaEHabilidade(){
        EasyMock.expect(atacante.atacar()).andReturn(50);
        EasyMock.expect(arma.calcularDano()).andReturn(25);
        EasyMock.expect(habilidade.getNome()).andReturn("Fúria");
        EasyMock.expect(habilidade.usarHabilidade("Fúria")).andReturn(true);
        EasyMock.expect(habilidade.efeito()).andReturn(10);
        EasyMock.expect(defensor.receberDano(85)).andReturn(40);

        EasyMock.replay(atacante);
        EasyMock.replay(defensor);
        EasyMock.replay(arma);
        EasyMock.replay(habilidade);
        EasyMock.replay(magia);

        Combate combate = new Combate(atacante, defensor, arma, habilidade);
        int danoFinal = combate.realizarAtaque();
        verify(atacante);
        verify(defensor);
        verify(arma);
        verify(habilidade);
        assertEquals(40, danoFinal);
    }

    @Test
    public void testeAtaqueMagicoSemArma(){
        EasyMock.expect(atacante.atacar()).andReturn(40);
        EasyMock.expect(magia.lancarMagia("Bola de Fogo!")).andReturn("Bola de Fogo!");
        EasyMock.expect(defensor.receberDano(40)).andReturn(20);

        EasyMock.replay(atacante);
        EasyMock.replay(defensor);
        EasyMock.replay(magia);

        Combate combate = new Combate(atacante, defensor, magia);
        int danoFinal = combate.realizarAtaqueMagico();
        String resultadoMagia = combate.usarMagia("Bola de Fogo!");
        verify(atacante);
        verify(defensor);
        verify(magia);
        assertEquals(20, danoFinal);
        assertEquals("Bola de Fogo!", resultadoMagia);
    }

    @Test
    public void testeDefesaParcial(){
        EasyMock.expect(atacante.atacar()).andReturn(60);
        EasyMock.expect(defensor.receberDano(60)).andReturn(45);

        EasyMock.replay(atacante);
        EasyMock.replay(defensor);

        Combate combate = new Combate(atacante, defensor, null);
        int danoFinal = combate.realizarAtaqueMagico();
        verify(atacante);
        verify(defensor);
        assertEquals(45, danoFinal);
    }
//    @Test
//    public void testeAtaqueSimples() {
//        EasyMock.expect(atacante.atacar()).andReturn(50);
//        EasyMock.expect(defensor.defender(50)).andReturn(30);
//
//        EasyMock.replay(atacante);
//        EasyMock.replay(defensor);
//
//        Combate combate = new Combate(atacante, defensor, null);
//        int danoFinal = combate.realizarAtaque();
//        verify(atacante);
//        verify(defensor);
//        assertEquals(30, danoFinal);
//    }
//
//    @Test
//    public void testeMagiaDeFogo() {
//        EasyMock.expect(magia.lancarMagia("Explosão de fogo!")).andReturn("Explosão de fogo!");
//        EasyMock.replay(magia);
//        Combate combate = new Combate(null, null, magia);
//        String resultadoMagia = combate.usarMagia("Explosão de fogo!");
//        verify(magia);
//        assertEquals("Explosão de fogo!", resultadoMagia);
//    }
//
//    @Test
//    public void testeDefesaInvalida(){
//        EasyMock.expect(atacante.atacar()).andReturn(40);
//        EasyMock.expect(defensor.defender(40)).andThrow(new IllegalArgumentException("Defesa inválida"));
//
//        EasyMock.replay(atacante);
//        EasyMock.replay(defensor);
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            Combate combate = new Combate(atacante, defensor, null);
//            combate.realizarAtaque();
//        });
//    }
//
//    @Test
//    public void testeAtaquesSeguidos(){
//        EasyMock.expect(atacante.atacar()).andReturn(20);
//        EasyMock.expect(defensor.defender(20)).andReturn(15);
//        EasyMock.expect(atacante.atacar()).andReturn(30);
//        EasyMock.expect(defensor.defender(30)).andReturn(25);
//
//        EasyMock.replay(atacante);
//        EasyMock.replay(defensor);
//
//        Combate combate = new Combate(atacante, defensor, null);
//        int primeiroDano = combate.realizarAtaque();
//        int segundoDano = combate.realizarAtaque();
//        verify(atacante);
//        verify(defensor);
//        assertEquals(15, primeiroDano);
//        assertEquals(25, segundoDano);
//    }
}