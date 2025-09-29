package org.example;

import java.util.Random;
import java.util.Scanner;

/**
 * Mini Jogo RPG do herói Taffeson
 * Objetivo: Demonstrar uso de Funções, Vetores, Matrizes e Teste Unitário em Java.
 */
public class JogoFuncoesComplexo {

    // ==============================
    // VARIÁVEIS PRINCIPAIS DO JOGO
    // ==============================
    static int vidaHeroi = 60;             // Vida inicial do herói
    static int vidaMonstro = 50;           // Vida inicial do monstro
    public static int pocao = 2;                  // Quantidade de poções disponíveis
    static int xp = 0;                     // Experiência (XP) do herói
    static boolean especialDisponivel = true; // Controle para o poder especial (só pode ser utilizado 1 vez)

    // Vetor para armazenar o histórico de ações do herói
    static String[] historico = new String[10];
    static int indexHistorico = 0;

    // Matriz para registrar a vida do herói e do monstro em cada turno
    // Coluna 0 -> Vida do herói | Coluna 1 -> Vida do monstro
    static int[][] registroTurnos = new int[20][2];
    static int turno = 0;

    // ==============================
    // METODO PRINCIPAL (fluxo do jogo)
    // ==============================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        introducaoHistoria(); // Mostra a introdução do jogo

        // Loop principal do jogo: só para quando um dos dois morrer
        while (vidaHeroi > 0 && vidaMonstro > 0) {
            mostrarStatus(); // Mostra status atual (vidas e poções)

            // Menu de escolhas do jogador
            System.out.println("Escolha sua ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar Poção");
            System.out.println("3 - Defender");
            System.out.println("4 - Poder Especial");
            System.out.println("5 - Fugir");

            int escolha = sc.nextInt();

            // ==============================
            // AÇÕES DO HERÓI
            // ==============================
            if (escolha == 1) {
                // Função que calcula dano no monstro
                vidaMonstro = atacar(vidaMonstro, rand);
                registrarAcao("Atacou o monstro!");

            } else if (escolha == 2) {
                // Função que recupera vida usando poção
                vidaHeroi = usarPocao(vidaHeroi, pocao, 60);
                if (pocao > 0) pocao--;
                registrarAcao("Usou uma poção!");

            } else if (escolha == 3) {
                // Função que apenas sinaliza defesa
                defender();
                registrarAcao("Defendeu!");

            } else if (escolha == 4) {
                // Função que causa dano fixo de 25
                if (especialDisponivel) {
                    vidaMonstro = poderEspecial(vidaMonstro);
                    especialDisponivel = false;
                    registrarAcao("Usou o poder especial!");
                } else {
                    System.out.println("❌ O poder especial já foi usado!");
                }

            } else if (escolha == 5) {
                fugir(); // Função que encerra o jogo
                return;

            } else {
                System.out.println("Opção inválida!");
                continue;
            }

            // ==============================
            // AÇÃO DO MONSTRO
            // ==============================
            if (vidaMonstro > 0) {
                vidaHeroi = ataqueMonstro(vidaHeroi, rand);
            }

            // Armazena os valores na matriz para exibir no final
            registroTurnos[turno][0] = vidaHeroi;
            registroTurnos[turno][1] = vidaMonstro;
            turno++;
        }

        // ==============================
        // RESULTADO FINAL
        // ==============================
        if (vidaMonstro <= 0) {
            xp = ganharXP(rand); // Função que gera XP aleatório
            System.out.println("🎉 Taffeson derrotou o monstro e ganhou " + xp + " XP!");
            System.out.println("🏆 O vilarejo foi salvo graças à bravura de Taffeson!");
        } else {
            System.out.println("💀 Taffeson foi derrotado... o vilarejo está em perigo!");
        }

        mostrarHistorico();       // Mostra vetor de ações realizadas
        mostrarRegistroTurnos();  // Mostra matriz com evolução das vidas
    }

    // ==============================
    // FUNÇÕES DO JOGO (com explicação)
    // ==============================

    /**
     * introducaoHistoria()
     * Mostra a história inicial do jogo.
     */
    public static void introducaoHistoria() {
        System.out.println("Era uma vez em um reino distante...");
        System.out.println("Um jovem herói chamado Taffeson foi escolhido para enfrentar um terrível monstro.");
        System.out.println("O destino do vilarejo depende de sua coragem e de suas escolhas!");
        System.out.println("Prepare-se para a batalha!\n");
    }

    /**
     * mostrarStatus()
     * Exibe a vida do herói, a vida do monstro e a quantidade de poções.
     */
    public static void mostrarStatus() {
        System.out.println("\n❤️ Vida de Taffeson: " + vidaHeroi + " | 🐉 Vida do Monstro: " + vidaMonstro);
        System.out.println("🎒 Poções restantes: " + pocao);
    }

    /**
     * atacar()
     * Causa dano ao monstro (8 a 12 de dano).
     * Existe chance de ataque crítico (20%) que dobra o dano.
     * Retorna a nova vida do monstro.
     */
    public static int atacar(int vidaMonstro, Random rand) {
        int dano = rand.nextInt(5) + 8; // entre 8 e 12
        boolean critico = rand.nextInt(100) < 20; // 20% crítico
        if (critico) {
            dano *= 2;
            System.out.println("💥 ATAQUE CRÍTICO!");
        }
        vidaMonstro -= dano;
        if (vidaMonstro < 0) vidaMonstro = 0;
        System.out.println("⚔️ Taffeson atacou causando " + dano + " de dano!");
        return vidaMonstro;
    }

    /**
     * usarPocao()
     * Recupera 15 de vida do herói, mas não ultrapassa o valor máximo.
     * Caso não haja poções, mostra aviso.
     */
    public static int usarPocao(int vidaHeroi, int pocao, int vidaMax) {
        if (pocao > 0) {
            vidaHeroi += 15;
            if (vidaHeroi > vidaMax) vidaHeroi = vidaMax;
            System.out.println("🧪 Você usou uma poção e recuperou 15 de vida!");
        } else {
            System.out.println("❌ Não há poções restantes!");
        }
        return vidaHeroi;
    }

    /**
     * defender()
     * Apenas exibe mensagem de que o herói está defendendo.
     * (poderia ser expandido para reduzir dano).
     */
    public static void defender() {
        System.out.println("🛡️ Taffeson se defendeu! O próximo dano será reduzido.");
    }

    /**
     * poderEspecial()
     * Pode ser usado apenas uma vez.
     * Causa 25 de dano fixo no monstro.
     */
    public static int poderEspecial(int vidaMonstro) {
        vidaMonstro -= 25;
        if (vidaMonstro < 0) vidaMonstro = 0;
        System.out.println("🌟 Taffeson usou o PODER ESPECIAL causando 25 de dano!");
        return vidaMonstro;
    }

    /**
     * fugir()
     * Encerra o jogo imediatamente com mensagem.
     */
    public static void fugir() {
        System.out.println("🏃‍♂️ Taffeson decidiu fugir da batalha... o vilarejo continua em perigo.");
    }

    /**
     * ataqueMonstro()
     * O monstro ataca o herói causando de 5 a 15 de dano.
     * Chance de crítico (15%) que dobra o dano.
     */
    public static int ataqueMonstro(int vidaHeroi, Random rand) {
        int dano = rand.nextInt(11) + 5; // entre 5 e 15
        boolean critico = rand.nextInt(100) < 15;
        if (critico) {
            dano *= 2;
            System.out.println("💥 O monstro acertou um CRÍTICO!");
        }
        vidaHeroi -= dano;
        if (vidaHeroi < 0) vidaHeroi = 0;
        System.out.println("🐉 O monstro atacou causando " + dano + " de dano!");
        return vidaHeroi;
    }

    /**
     * ganharXP()
     * Retorna a quantidade de XP aleatória (10 a 30).
     * Chamado quando o herói vence.
     */
    public static int ganharXP(Random rand) {
        int xpGanho = rand.nextInt(21) + 10; // entre 10 e 30
        return xpGanho;
    }

    // ==============================
    // FUNÇÕES AUXILIARES (Vetores e Matrizes)
    // ==============================

    /**
     * registrarAcao()
     * Armazena no vetor 'historico' a última ação do jogador.
     */
    public static void registrarAcao(String acao) {
        if (indexHistorico < historico.length) {
            historico[indexHistorico] = acao;
            indexHistorico++;
        }
    }

    /**
     * mostrarHistorico()
     * Exibe todas as ações armazenadas no vetor.
     */
    public static void mostrarHistorico() {
        System.out.println("\n Histórico de ações do herói:");
        for (String acao : historico) {
            if (acao != null) {
                System.out.println("- " + acao);
            }
        }
    }

    /**
     * mostrarRegistroTurnos()
     * Exibe a matriz contendo a evolução das vidas do herói e do monstro
     * ao longo de cada turno.
     */
    public static void mostrarRegistroTurnos() {
        System.out.println("\n Registro de vidas (Turnos):");
        for (int i = 0; i < turno; i++) {
            System.out.println("Turno " + (i + 1) + " → Vida Herói: " +
                    registroTurnos[i][0] + " | Vida Monstro: " + registroTurnos[i][1]);
        }
    }

}
