package Central;

import App1.AppTerminal;
import App2.*;

import ClassService.*;
import MessageService.*;
import TestService.*;
import UserService.*;

public class Main {

    public static void main(String[] args){

        UsuarioService usuarioService =
                new UsuarioService();

        TurmaService turmaService =
                new TurmaService();

        MensagemService mensagemService =
                new MensagemService();

        AvaliacaoService avaliacaoService =
                new AvaliacaoService();

        Framework ava =
                new AppVirtual(
                        usuarioService,
                        turmaService,
                        mensagemService,
                        avaliacaoService
                );

        ava.iniciarAVA();

    }

}