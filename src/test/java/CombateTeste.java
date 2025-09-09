import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.kleberson.interfaces.Atacante;
import org.kleberson.interfaces.Defensor;
import org.kleberson.interfaces.Magia;
import org.kleberson.model.Combate;

import static org.easymock.EasyMock.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CombateTeste {
    Atacante atacante = EasyMock.createMock(Atacante.class);
    Defensor defensor = EasyMock.createMock(Defensor.class);
    Magia magia = EasyMock.createMock(Magia.class);

    @Test
    public void testeAtaqueSimples() {
        EasyMock.expect(atacante.atacar()).andReturn(50);
        EasyMock.expect(defensor.defender(50)).andReturn(30);

        EasyMock.replay(atacante);
        EasyMock.replay(defensor);

        Combate combate = new Combate(atacante, defensor, null);
        int danoFinal = combate.realizarAtaque();
        verify(atacante);
        verify(defensor);
        assertEquals(30, danoFinal);
    }

    @Test
    public void testeMagiaDeFogo() {
        EasyMock.expect(magia.lancarMagia("Explosão de fogo!")).andReturn("Explosão de fogo!");
        EasyMock.replay(magia);
        Combate combate = new Combate(null, null, magia);
        String resultadoMagia = combate.usarMagia("Explosão de fogo!");
        verify(magia);
        assertEquals("Explosão de fogo!", resultadoMagia);
    }

    @Test
    public void testeDefesaInvalida(){
        EasyMock.expect(atacante.atacar()).andReturn(40);
        EasyMock.expect(defensor.defender(40)).andThrow(new IllegalArgumentException("Defesa inválida"));

        EasyMock.replay(atacante);
        EasyMock.replay(defensor);

        assertThrows(IllegalArgumentException.class, () -> {
            Combate combate = new Combate(atacante, defensor, null);
            combate.realizarAtaque();
        });
    }

    @Test
    public void testeAtaquesSeguidos(){
        EasyMock.expect(atacante.atacar()).andReturn(20);
        EasyMock.expect(defensor.defender(20)).andReturn(15);
        EasyMock.expect(atacante.atacar()).andReturn(30);
        EasyMock.expect(defensor.defender(30)).andReturn(25);

        EasyMock.replay(atacante);
        EasyMock.replay(defensor);

        Combate combate = new Combate(atacante, defensor, null);
        int primeiroDano = combate.realizarAtaque();
        int segundoDano = combate.realizarAtaque();
        verify(atacante);
        verify(defensor);
        assertEquals(15, primeiroDano);
        assertEquals(25, segundoDano);
    }
}