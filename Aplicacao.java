import java.util.Scanner;

public class Aplicacao {

    private Scanner scan = new Scanner(System.in);
    private Estado estadoAtual = Estado.MENU;

    private int pontuacao = 0;

    // TELAS
    private Tela telaMenu;
    private Tela telaInfo;

    private Tela telaMiniJogoNv1;
    private Tela telaMiniJogoNv2;
    private Tela telaMiniJogoNv3;
    private Tela telaMiniJogoNv4;
    private Tela telaMiniJogoNv5;
    private Tela telaMiniJogoFinal;

    private Tela telaQuizNv1;
    private Tela telaQuizNv2;
    private Tela telaQuizNv3;
    private Tela telaQuizNv4;
    private Tela telaQuizNv5;
    private Tela telaQuizPontuacao;


    public void iniciar() {
        criarTelas();
        executar();
    }

    private void criarTelas() {

        telaMenu = new Tela(
            "                              MENU PRINCIPAL                             ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ",
                "    /$$$$$$                      /$$                  /$$$$$$            ",
                "   /$$__  $$                    | $$                 /$$__  $$    /$$    ",
                "  | $$  \\__/  /$$$$$$  /$$$$$$$ | $$$$$$$   /$$$$$$ | $$  \\__/   | $$    ",
                "  |  $$$$$$  /$$__  $$| $$__  $$| $$__  $$ |____  $$|  $$$$$$  /$$$$$$$$ ",
                "   \\____  $$| $$$$$$$$| $$  \\ $$| $$  \\ $$  /$$$$$$$ \\____  $$|__  $$__/ ",
                "   /$$  \\ $$| $$_____/| $$  | $$| $$  | $$ /$$__  $$ /$$  \\ $$   | $$    ",
                "  |  $$$$$$/|  $$$$$$$| $$  | $$| $$  | $$|  $$$$$$$|  $$$$$$/   |__/    ",
                "   \\______/  \\_______/|__/  |__/|__/  |__/ \\_______/ \\______/            ",
                "                                                                         ",
                "                         Bem-vindo ao \"SenhaS+\"!                         ",
                "                                                                         ",
                "     O seu programa favorito de conscientização de segurança digital!    ",
                "            E o nosso assunto é (com muita surpresa): senhas.            ",
                "                                                                         ",
                "      Neste pequeno programa, você vai participar de um jogo simples     ",
                "      que demonstra, na prática, como as senhas realmente funcionam.     ",
                "     A proposta é mostrar o quão fácil (ou rápido) pode ser descobrir    ",
                "      certas combinações e por que escolher bem faz toda a diferença.    ",
                "                                                                         ",
                "       Ao final, há um pequeno quiz para testar se você realmente        ",
                "                entendeu os pontos principais. Boa sorte!                ",
                "                                                                         "
            },
            new String[] {
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                            1. Jogar MiniJogo                            ",
                "                       2. Testar seus conhecimentos                      ",
                "                           3. Mais Informações                           ",
                "                                 4. Sair                                 ",
                "                                                                         "
            }
        );

        telaInfo = new Tela(
            "                               INFORMACOES                               ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "       Neste programa, o objetivo é demonstrar de forma prática o        ",
                "      que define uma senha segura, e por que certas escolhas podem       ",
                "            comprometer a proteção de uma conta. Ao interagir            ",
                "         com o mini jogo e o quiz, o usuário poderá observar como        ",
                "        combinações simples podem ser descobertas com facilidade,        ",
                "           enquanto senhas mais bem construídas oferecem maior           ",
                "                               resistência.                              ",
                "                                                                         ",
                "           Além disso, são citadas outras formas de aumentar a           ",
                "           segurança das contas, como o uso de senhas únicas e           ",
                "                     métodos adicionais de proteção.                     ",
                "                                                                         ",
                "         A proposta é evidenciar que a segurança digital depende         ",
                "           de escolhas conscientes e de bons hábitos no uso de           ",
                "                                 senhas.                                 ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                       Um trabalho por John William                      ",
                "                                                                         "
            },
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                            1. Voltar ao menu                            ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );

        telaMiniJogoNv1 = new Tela(
            "                           MINI JOGO - NÍVEL 1                           ",
            "           Use somernte letras minúsculas ok? Tente Novamente!            ",
            new String[] {
                "                                                                         ",
                "                                              ___________________        ",
                "                                             /                  /|       ",
                "                                            /                  / |       ",
                "                                           /                  /  |       ",
                "                                          /__________________/   |       ",
                "   Bem vindo ao MiniJogo do \"SenhaS+\"!   |                   |   |       ",
                "    vamos começar com algo básico ok?    |     |       |     |   |       ",
                "     eu te desafio a fazer uma senha     |     |       |     |   |       ",
                "      que eu não consiga adivinhar!      |     _________     |   /       ",
                "                                         |     \\       /     |  /        ",
                "     Entretanto ela só vai poder ter     |      `.___.'      | /_        ",
                "           letras minúsculas!            |___________________|/ /|       ",
                "                                           /___________________/ |       ",
                "   nada de números, letras maiúsculas     |                    | |       ",
                "       ou caracteres especiais ok?        | +++ . .            | |__     ",
                "                                          |                    | |/ \\    ",
                "                                          | -- + +             | /  /    ",
                "                                          |____________________|/  /     ",
                "                                         /_____________________/  /      ",
                "                                         \\_____________________\\_/       ",
                "                                                                         " 
            },
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "             Digite uma senha somente com letras minusculas:             ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );

        telaMiniJogoNv2 = new Tela(
            "                           MINI JOGO - NÍVEL 2                           ",
            "    Você precisa de números para aumentar a segurança! Tente Novamente!   ",
            new String[] {
                "                                                                         ",     
                "                                              ___________________        ",     
                "                                             /                  /|       ",     
                "             Muito bom!!!                   /                  / |       ",     
                "                                           /                  /  |       ",     
                "    Mas você só conseguiu por que         /__________________/   |       ",     
                "   minha configuração não é tao boa      |                   |   |       ",     
                "    vamos ver se você lida com meu       |     |       |     |   |       ",     
                "         upgrade mk10 i7700!             |     |       |     |   |       ",     
                "                                         |     _________     |   /       ",     
                "  Estou tão confiante que vou deixar     |     \\       /     |  /        ",    
                "       até você usar números!!           |      `.___.'      | /_        ",     
                "                                         |___________________|/ /|       ",     
                "   Obs: ainda que tenha conseguido         /___________________/ |       ",     
                "     usando só letras minúsculas,         |                    | |       ",     
                "   saiba que em um caso real, usar        | +++ . .            | |__     ",     
                "   palavras reais ou nomes próprios       |                    | |/ \\    ",    
                "       deixa a senha beeeeeeem            | -- + +             | /  /    ",     
                "         mais fraca, cuidado!             |____________________|/  /     ",     
                "                                         /_____________________/  /      ",     
                "                                         \\_____________________\\_/       ",   
                "                                                                         "      
            },
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "               Digite uma senha com caractéres e números:                ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );

        telaMiniJogoNv3 = new Tela(
            "                           MINI JOGO - NÍVEL 3                           ",
            "      Precisamos de letras minusculas e maiusculas! Tente Novamente!     ",
            new String[] {
                "                                                                         ",  
                "                                              ___________________        ",  
                "                                             /                  /|       ",  
                "                                            /                  / |       ",  
                "                                           /                  /  |       ",  
                "                Caramba!!!                /__________________/   |       ",  
                "                                         |                   |   |       ",  
                "          Mas agora você não vai         |     |       |     |   |       ",  
                "         conseguir, é impossivel,        |     |       |     |   |       ",  
                "             agora eu vou até            |     _________     |   /       ",  
                "         deixar você usar letras         |     \\       /     |  /        ", 
                "               maiúsculas!               |      `.___.'      | /_        ",  
                "                                         |___________________|/ /|       ",  
                "        Vamos ver se você consegue         /___________________/ |       ",  
                "          fazer uma senha segura          |                    | |       ",  
                "               somente com                | +++ . .            | |__     ",  
                "            letras e números!             |                    | |/ \\    ", 
                "                                          | -- + +             | /  /    ",  
                "                                          |____________________|/  /     ",  
                "                                         /_____________________/  /      ",  
                "                                         \\_____________________\\_/       ",
                "                                                                         "   
            },
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "                Digite uma senha com letras minúsculas,                  ",
                "                          maiúsculas e números:                          ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );

        telaMiniJogoNv4 = new Tela(
            "                           MINI JOGO - NÍVEL 4                           ",
            "            Lembre-se das regras anteriores! Tente Novamente!            ",
            new String[] {
                "                                                                         ",
                "                                              ___________________        ",
                "                                             /                  /|       ",
                "                                            /                  / |       ",
                "                                           /                  /  |       ",
                "             Impressionante!              /__________________/   |       ",
                "                                         |                   |   |       ",
                "        Você já entendeu bastante        |     |       |     |   |       ",
                "          sobre senhas seguras...        |     |       |     |   |       ",
                "                                         |     _________     |   /       ",
                "        Mas ainda falta um detalhe       |     \\       /     |  /        ",
                "             muito importante:           |      `.___.'      | /_        ",
                "                                         |___________________|/ /|       ",
                "         os caracteres especiais!          /___________________/ |       ",
                "                                          |                    | |       ",
                "          Símbolos como @ # $ % & *       | +++ . .            | |__     ",
                "         aumentam muito a segurança       |                    | |/ \\    ",
                "           da sua senha. Vamos ver        | -- + +             | /  /    ",
                "             se você consegue!            |____________________|/  /     ",
                "                                         /_____________________/  /      ",
                "                                         \\_____________________\\_/       ",
                "                                                                         "
            },
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "         Digite uma senha com letras maiúsculas, minúsculas,             ",
                "                  números e caracteres especiais:                        ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );

        telaMiniJogoNv5 = new Tela(
            "                           MINI JOGO - NÍVEL 5                           ",
            "         Talvez sua senha esteja muito curta... Tente Novamente!         ",
            new String[] {
                "                                                                         ",
                "                                              ___________________        ",
                "                                             /                  /|       ",
                "                                            /                  / |       ",
                "                                           /                  /  |       ",
                "                Incrível!                 /__________________/   |       ",
                "                                         |                   |   |       ",
                "       Agora você já conhece quase       |     |       |     |   |       ",
                "        todos os elementos de uma        |     |       |     |   |       ",
                "          senha realmente forte.         |     _________     |   /       ",
                "                                         |     \\       /     |  /        ",
                "     Mas existe outro fator crucial:     |      `.___.'      | /_        ",
                "                                         |___________________|/ /|       ",
                "               o tamanho!                  /___________________/ |       ",
                "                                          |                    | |       ",
                "       Senhas longas são muito mais       | +++ . .            | |__     ",
                "        difíceis de quebrar, mesmo        |                    | |/ \\    ",
                "     quando parte delas é previsível.     | -- + +             | /  /    ",
                "                                          |____________________|/  /     ",
                "                                         /_____________________/  /      ",
                "                                         \\_____________________\\_/       ",
                "                                                                         "
            },
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "            Use tudo que tem para fazer uma senha forte...               ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );

        telaMiniJogoFinal = new Tela(
            "                            MINI JOGO - FINAL                            ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "                   PARABÉNS! VOCÊ CONCLUIU O MINI JOGO                   ",
                "                                                                         ",
                "           Durante os desafios, foi possível perceber como cada          ",
                "           elemento adicional aumenta a segurança de uma senha.          ",
                "                                                                         ",
                "                   Uma senha forte normalmente possui:                   ",
                "                                                                         ",
                "                           - Letras minúsculas                           ",
                "                           - Letras maiúsculas                           ",
                "                           - Números                                     ",
                "                           - Caracteres especiais                        ",
                "                           - Um tamanho longo                            ",
                "                                                                         ",
                "            Além disso, evitar nomes, datas e palavras comuns            ",
                "                  também é essencial para sua proteção.                  ",
                "                                                                         ",
                "                  Agora você já entende muito mais sobre                 ",
                "                      segurança de senhas digitais!                      ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            },
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                            1. Voltar ao menu                            ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );

        telaQuizNv1 = new Tela(
            "                               QUIZ - NÍVEL 1                            ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "             _________                                                   ",
                "          ,-'         `-.                                                ",
                "        ,'               `.                                              ",
                "       /      |     |      \\                                             ",
                "      ;       |     |       :       Vamos testar seus conhecimentos?     ",
                "      |                     |                                            ",
                "      :       `.   .'       ;       Use o que aprendeu com o MiniJogo    ",
                "       \\        `.'        /          para responder as perguntas!       ",
                "        `.               ,'                                              ",
                "          '-._________,-'                       Vamos lá!                ",
                "            \\ ------- /                                                  ",
                "            |`-------'|              Quais o(s) principal(is) pontos     ",
                "            \\ ------- /              para garantir uma senha segura      ",
                "            |`-------'|                      e boa para uso?             ",
                "            \\ ------- /                                                  ",
                "             `-------'                                                   ",
                "               |___|                                                     ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         " 
            },
            new String[] {
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                  1. Ter letras minúsculas e maiúsculas                  ",
                "                       2. Ter caracteres especiais                       ",
                "                             3. Ter números                              ",
                "                         4. Todos os anteriores                          ",
                "                                                                         "
            }
        );

                telaQuizNv2 = new Tela(
            "                               QUIZ - NÍVEL 2                            ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ", 
                "                                                                         ", 
                "             _________                                                   ", 
                "          ,-'         `-.                                                ", 
                "        ,'               `.                                              ", 
                "       /      |     |      \\                                             ",
                "      ;       |     |       :       Vamos testar seus conhecimentos?     ", 
                "      |                     |                                            ", 
                "      :       `.   .'       ;                                            ", 
                "       \\        `.'        /      Algumas senhas parecem complexas,      ",
                "        `.               ,'         mas ainda podem ser facilmente       ", 
                "          '-._________,-'              descobertas por programas         ", 
                "            \\ ------- /                     automáticos.                 ",
                "            |`-------'|                                                  ", 
                "            \\ ------- /                Qual das opções abaixos           ",
                "            |`-------'|             representa a senha mais segura?      ", 
                "            \\ ------- /                                                  ",
                "             `-------'                                                   ", 
                "               |___|                                                     ", 
                "                                                                         ", 
                "                                                                         ", 
                "                                                                         "  
            },
            new String[] {
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                                1. Hb7!kV                                ",
                "                               2. joao2025                               ",
                "                              3. @L7p#Q9x!2                              ",
                "                         4. senhadosamulealmeida                         ",
                "                                                                         "
            }
        );

                telaQuizNv3 = new Tela(
            "                               QUIZ - NÍVEL 3                            ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ", 
                "                                                                         ", 
                "             _________                                                   ", 
                "          ,-'         `-.                                                ", 
                "        ,'               `.                                              ", 
                "       /      |     |      \\                                             ",
                "      ;       |     |       :       Vamos testar seus conhecimentos?     ", 
                "      |                     |                                            ", 
                "      :       `.   .'       ;                                            ", 
                "       \\        `.'        /           Quanto maior uma senha,           ",
                "        `.               ,'          maior o número de combinações       ", 
                "          '-._________,-'           possíveis, dificultando ataques      ", 
                "            \\ ------- /                    de força bruta.               ",
                "            |`-------'|                                                  ", 
                "            \\ ------- /                 O que mais aumenta a             ",
                "            |`-------'|                 segurança matemática de          ", 
                "            \\ ------- /                      uma senha?                  ",
                "             `-------'                                                   ", 
                "               |___|                                                     ", 
                "                                                                         ", 
                "                                                                         ", 
                "                                                                         "  
            },
            new String[] {
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                         1. Usar apenas números                          ",
                "                       2. Tornar a senha mais longa                      ",
                "                        3. Colocar o nome completo                       ",
                "                       4. Repetir caracteres iguais                      ",
                "                                                                         "
            }
        );

                telaQuizNv4 = new Tela(
            "                               QUIZ - NÍVEL 4                            ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ", 
                "                                                                         ", 
                "             _________                                                   ", 
                "          ,-'         `-.                                                ", 
                "        ,'               `.                                              ", 
                "       /      |     |      \\                                             ",
                "      ;       |     |       :       Vamos testar seus conhecimentos?     ", 
                "      |                     |                                            ", 
                "      :       `.   .'       ;                                            ", 
                "       \\        `.'        /        Muitas pessoas usam informaçõe       ",
                "        `.               ,'           pessoais em senhas por serem       ", 
                "          '-._________,-'            fáceis de lembrar. Porém, isso      ", 
                "            \\ ------- /                pode facilitar ataques.           ",
                "            |`-------'|                                                  ", 
                "            \\ ------- /               O que deve ser evitado ao          ",
                "            |`-------'|                     criar uma senha?             ", 
                "            \\ ------- /                                                  ",
                "             `-------'                                                   ", 
                "               |___|                                                     ", 
                "                                                                         ", 
                "                                                                         ", 
                "                                                                         "  
            },
            new String[] {
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                       1. Misturar letras e números                      ",
                "          2. Usar informações pessoais, como data de nascimento          ",
                "                     3. Utilizar caracteres especiais                    ",
                "                          4. Criar senhas longas                         ",
                "                                                                         "
            }
        );

                telaQuizNv5 = new Tela(
            "                               QUIZ - NÍVEL 5                            ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "             _________                                                   ",
                "          ,-'         `-.                                                ",
                "        ,'               `.                                              ",
                "       /      |     |      \\                                             ",
                "      ;       |     |       :       Vamos testar seus conhecimentos?     ",
                "      |                     |                                            ",
                "      :       `.   .'       ;                                            ",
                "       \\        `.'        /          Mesmo com uma senha forte,         ",
                "        `.               ,'            existem formas adicionais         ",
                "          '-._________,-'                  de proteger contas            ",
                "            \\ ------- /               digitais contra invasões.          ",
                "            |`-------'|                                                  ",
                "            \\ ------- /               Qual prática aumenta ainda         ",
                "            |`-------'|                 mais a segurança de uma          ",
                "            \\ ------- /                     conta online?                ",
                "             `-------'                                                   ",
                "               |___|                                                     ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            },
            new String[] {
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "              1. Compartilhar a senha com amigos como backup             ",
                "                 2. Usar a mesma senha em todos os sites                 ",
                "                 3. Ativar a autenticação em dois fatores                ",
                "              4. Criar senhas curtas para lembrar facilmente             ",
                "                                                                         "
            }
        );

                telaQuizPontuacao = new Tela(
            "                            QUIZ - NÍVEL FINAL                           ",
            "                     Opção Inválida! Tente Novamente!                    ",
            new String[] {
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                             QUIZ FINALIZADO!                            ",
                "                                                                         ",
                "                 Confira abaixo o resultado do seu teste.                ",
                "                                                                         ",
                "           Quanto maior sua pontuação, melhor seu entendimento           ",
                "                        sobre segurança de senhas.                       ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            },
            new String[] {
                "                                                                         ",
                "               Digite um número para selecionar sua opção:               ",
                "                                                                         ",
                "                            1. Voltar ao menu                            ",
                "                                                                         ",
                "                                                                         ",
                "                                                                         "
            }
        );
    }

    private void executar() {

        while (estadoAtual != Estado.SAIR) {
            switch (estadoAtual) {
                case MENU:
                    estadoAtual = telaMenu();
                    break;

                case INFORMACOES:
                    estadoAtual = telaInformacoes();
                    break;

                case MINIJOGO1:
                    estadoAtual = miniJogo1();
                    break;

                case MINIJOGO2:
                    estadoAtual = miniJogo2();
                    break;

                case MINIJOGO3:
                    estadoAtual = miniJogo3();
                    break;

                case MINIJOGO4:
                    estadoAtual = miniJogo4();
                    break;

                case MINIJOGO5:
                    estadoAtual = miniJogo5();
                    break;

                case MINIJOGO_FINAL:
                    estadoAtual = miniJogoFinal();
                    break;

                case QUIZ1:
                    estadoAtual = quiz(1);
                    break;

                case QUIZ2:
                    estadoAtual = quiz(2);
                    break;

                case QUIZ3:
                    estadoAtual = quiz(3);
                    break;

                case QUIZ4:
                    estadoAtual = quiz(4);
                    break;

                case QUIZ5:
                    estadoAtual = quiz(5);
                    break;

                case RESULTADO_QUIZ:
                    estadoAtual = resultadoQuiz();
                    break;

                default:
                    estadoAtual = Estado.SAIR;
            }
        }
    }

    private Estado telaMenu() {
        telaMenu.printTela();
        int op = ler();

        switch (op) {

            case 1:
                telaMenu.erro = false;
                return Estado.MINIJOGO1;

            case 2:
                telaMenu.erro = false;
                pontuacao = 0;
                return Estado.QUIZ1;

            case 3:
                telaMenu.erro = false;
                return Estado.INFORMACOES;

            case 4:
                telaMenu.erro = false;
                return Estado.SAIR;

            default:
                telaMenu.erro = true;
                return Estado.MENU;
        }
    }

    private Estado telaInformacoes() {
        telaInfo.printTela();
        int op = ler();

        if (op == 1) {
            telaInfo.erro = false;
            return Estado.MENU;

        } else {
            telaInfo.erro = true;
            return Estado.INFORMACOES;
        }
    }

    // Lógica do Mini Jogo: cada fase tem uma regra diferente para validar a senha,
    // e se o usuário errar, ele fica na mesma tela até acertar
    // e só depois passa para o próximo nível
    private Estado miniJogo1() {
        telaMiniJogoNv1.printTela();
        String senha = scan.nextLine().trim();

        // somente letras minúsculas
        if (senha.matches("[a-z]+")) {
            telaMiniJogoNv1.erro = false;
            return Estado.MINIJOGO2;

        } else {
            telaMiniJogoNv1.erro = true;
            return Estado.MINIJOGO1;
        }
    }

    private Estado miniJogo2() {
        telaMiniJogoNv2.printTela();
        String senha = scan.nextLine().trim();

        // letras + números
        if (senha.matches("^(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z\\d]+$")) {
            telaMiniJogoNv2.erro = false;
            return Estado.MINIJOGO3;

        } else {
            telaMiniJogoNv2.erro = true;
            return Estado.MINIJOGO2;
        }
    }

    private Estado miniJogo3() {
        telaMiniJogoNv3.printTela();
        String senha = scan.nextLine().trim();

        // minúscula + maiúscula + número
        if (senha.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]+$")) {
            telaMiniJogoNv3.erro = false;
            return Estado.MINIJOGO4;

        } else {
            telaMiniJogoNv3.erro = true;
            return Estado.MINIJOGO3;
        }
    }

    private Estado miniJogo4() {
        telaMiniJogoNv4.printTela();
        String senha = scan.nextLine().trim();

        // minúscula + maiúscula + número + especial
        if (senha.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).+$")) {
            telaMiniJogoNv4.erro = false;
            return Estado.MINIJOGO5;

        } else {
            telaMiniJogoNv4.erro = true;
            return Estado.MINIJOGO4;
        }
    }

    private Estado miniJogo5() {
        telaMiniJogoNv5.printTela();
        String senha = scan.nextLine().trim();

        // minúscula + maiúscula + número + especial + mínimo 14 caracteres
        if (senha.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{14,}$")) {
            telaMiniJogoNv5.erro = false;
            return Estado.MINIJOGO_FINAL;

        } else {
            telaMiniJogoNv5.erro = true;
            return Estado.MINIJOGO5;
        }
    }

    private Estado miniJogoFinal() {
        telaMiniJogoFinal.printTela();
        int op = ler();

        if (op == 1) {
            telaMiniJogoFinal.erro = false;
            return Estado.MENU;

        } else {
            telaMiniJogoFinal.erro = true;
            return Estado.MINIJOGO_FINAL;
        }
    }

    // Lógica do quiz: Cada quiz tem uma pergunta diferente, acumulando pontos para cada resposta correta,
    // e se o usuário errar, ele passa para a proxima pergunta, mesmo errando
    private Estado quiz(int numero) {

        // seleciona a tela do quiz atual com base no número do quiz
        Tela telaAtual = switch (numero) {
            case 1 -> telaQuizNv1;
            case 2 -> telaQuizNv2;
            case 3 -> telaQuizNv3;
            case 4 -> telaQuizNv4;
            case 5 -> telaQuizNv5;

            default -> null;
        };

        // se por algum motivo a tela for nula, volta para o menu (isso não deveria acontecer, mas vai que né)
        if (telaAtual == null) {
            return Estado.MENU;
        }

        telaAtual.printTela();

        int resp = ler();

        // valida opções
        if (resp < 1 || resp > 4) {

            telaAtual.erro = true;

            return switch (numero) {

                case 1 -> Estado.QUIZ1;
                case 2 -> Estado.QUIZ2;
                case 3 -> Estado.QUIZ3;
                case 4 -> Estado.QUIZ4;
                case 5 -> Estado.QUIZ5;

                default -> Estado.MENU;
            };
        }

        telaAtual.erro = false;

        // respostas corretas
        int correta = switch (numero) {

            case 1 -> 4;
            case 2 -> 3;
            case 3 -> 2;
            case 4 -> 2;
            case 5 -> 3;

            default -> -1;
        };

        if (resp == correta) {
            pontuacao++;
        }

        return switch (numero) {

            case 1 -> Estado.QUIZ2;
            case 2 -> Estado.QUIZ3;
            case 3 -> Estado.QUIZ4;
            case 4 -> Estado.QUIZ5;
            case 5 -> Estado.RESULTADO_QUIZ;

            default -> Estado.MENU;
        };
    }

    private Estado resultadoQuiz() {
        telaQuizPontuacao.printTela();

        System.out.println("\n                           Sua pontuação final: " + pontuacao + "/5\n");

        if (pontuacao == 5) {
            System.out.println("                      Excelente! Você dominou o assunto.\n");

        } else if (pontuacao >= 3) {
            System.out.println("                  Bom resultado! Você entendeu os conceitos.\n");

        } else {
            System.out.println("                           Melhor ir estudar hem...\n");
        }

        int op = ler();

        if (op == 1) {
            telaQuizPontuacao.erro = false;
            pontuacao = 0;
            return Estado.MENU;

        } else {
            telaQuizPontuacao.erro = true;
            return Estado.RESULTADO_QUIZ;
        }
    }

    // ===== UTILITÁRIO =====
    private int ler() {

        try {
            // tenta ler um número inteiro da entrada
            return Integer.parseInt(scan.nextLine());

        } catch (Exception e) {
            // se der erro, tipo o usuário digitar algo que não é número, retorna -1 para dizer que é opção inválida
            return -1;
        }
    }

}