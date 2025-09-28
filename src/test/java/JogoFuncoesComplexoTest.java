import static org.example.JogoFuncoesComplexo.pocao;
import static org.junit.jupiter.api.Assertions.*;

import org.example.JogoFuncoesComplexo;
import org.junit.jupiter.api.Test;
import java.util.Random;

public class JogoFuncoesComplexoTest {

    @Test
    public void testAtacar_reduzVidaDoMonstro() {
        Random rand = new Random(1); // semente fixa para determinismo
        int vidaMonstro = 50;
        int novaVida = JogoFuncoesComplexo.atacar(vidaMonstro, rand);

        // Verifica que a vida do monstro diminuiu (não precisa testar o número exato)
        assertTrue(novaVida < vidaMonstro, "Monstro deve perder vida após ataque");
    }

    @Test
    public void testUsarPocao_recuperaVidaEconsomePoção() {
        int vidaHeroi = 40;
        int pocao = 1;       // número de poções
        int vidaMax = 100;   // vida máxima

        int novaVida = JogoFuncoesComplexo.usarPocao(vidaHeroi, pocao, vidaMax);

        // Verifica cura
        assertEquals(55, novaVida, "Vida deve aumentar em 15 (40 -> 55)");
    }
}
