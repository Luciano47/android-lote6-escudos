package com.luciano.escudos6;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 6: loja, bolsa e producao rodando no Android Studio.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true;
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static String norm(String s) { return s == null ? "" : s.trim().toLowerCase(Locale.ROOT); }

    // 1) Todas as Curvas Intimas: tamanho P a Plus; fora Sudeste/Sul/Nordeste tem acrescimo
    public static boolean tamanhoValido(String tamanho) {
        return Set.of("p","m","g","gg","plus").contains(norm(tamanho));
    }
    public static boolean temAcrescimoEntrega(String regiao) {
        return !Set.of("sudeste","sul","nordeste").contains(norm(regiao));
    }

    // 2) Acompanha Bolsa: avisa variacao de 3% ou mais; nunca compra nem vende
    public static boolean alertaBolsa(double variacaoPercentual) {
        return Math.abs(variacaoPercentual) >= 3.0;
    }
    public static double proventoTotal(double porCota, int cotas) {
        return (porCota < 0 || cotas < 0) ? 0 : porCota * cotas;
    }

    // 3) Comite Diario de Producao: conta o dia e aponta pendencia aberta
    public static boolean diaProdutivo(int publicados, int testados) {
        return publicados > 0 && testados >= publicados;
    }
    public static int pendencias(int total, int concluidas) {
        return Math.max(0, total - concluidas);
    }

    // 4) Resumo de Vendas: soma do dia, sem inventar numero
    public static double totalVendas(double... valores) {
        double soma = 0;
        for (double v : valores) if (v > 0) soma += v;
        return soma;
    }
    public static boolean estoqueBaixo(int estoque) { return estoque >= 0 && estoque <= 3; }

    // 5) Rotina das Redes: so posta com aprovacao; nunca repete texto postado
    public static boolean podePostar(boolean aprovado, boolean jaPostado) {
        return aprovado && !jaPostado;
    }

    // 6) Video Passo a Passo: instalacao + bloqueio explicados, voz forte
    public static boolean videoPronto(boolean instalacao, boolean bloqueio, boolean vozForte, boolean teste100) {
        return instalacao && bloqueio && vozForte && teste100;
    }

    // 7) Publicacao Segura: so site oficial e com teste aprovado antes
    public static boolean podePublicar(String site, boolean testeAprovado) {
        String s = norm(site);
        boolean oficial = s.contains("github.com") || s.contains("github.io")
                || s.contains("netlify.app") || s.contains("app.netlify.com");
        return oficial && testeAprovado;
    }

    // 8) Mosca em Todos: fracao protegida da varredura, sem exagerar
    public static double fracaoComMosca(int comMosca, int total) {
        if (total <= 0 || comMosca < 0) return 0;
        return Math.min(1.0, (double) comMosca / total);
    }
    public static boolean varreduraCompleta(int comMosca, int total) {
        return total > 0 && comMosca >= total;
    }

    // 9) Perfil para Emprego: contagem mostrada confere com a verificada
    public static boolean contagemConfere(int mostrada, int verificada) {
        return mostrada > 0 && mostrada == verificada;
    }
    public static boolean perfilPronto(boolean abertoOportunidades, boolean linksOk, boolean contagemOk) {
        return abertoOportunidades && linksOk && contagemOk;
    }

    // 10) Teste no Android Studio: clone, Sync e Run; erro registrado pra corrigir
    public static boolean prontoParaRun(boolean clonou, boolean syncOk, boolean aparelhoEscolhido) {
        return clonou && syncOk && aparelhoEscolhido;
    }
    public static boolean erroParaCorrigir(String erro) {
        return erro != null && !erro.trim().isEmpty();
    }

    public static String demonstracao() {
        Mosca mosca = new Mosca("lote6");
        return "1. Todas as Curvas: tamanho Plus " + tamanhoValido("plus")
            + ", acrescimo fora do eixo " + temAcrescimoEntrega("norte") + "\n"
            + "2. Acompanha Bolsa: alerta 3% " + alertaBolsa(-3.2) + "\n"
            + "3. Comite Diario: dia produtivo " + diaProdutivo(2, 2) + "\n"
            + "4. Resumo de Vendas: total R$ " + totalVendas(50, 30) + "\n"
            + "5. Rotina das Redes: posta so aprovado " + podePostar(true, false) + "\n"
            + "6. Video Passo a Passo: pronto " + videoPronto(true, true, true, true) + "\n"
            + "7. Publicacao Segura: GitHub testado " + podePublicar("github.com", true) + "\n"
            + "8. Mosca em Todos: fracao " + fracaoComMosca(71, 128) + "\n"
            + "9. Perfil para Emprego: contagem confere " + contagemConfere(128, 128) + "\n"
            + "10. Teste Android Studio: pronto Run " + prontoParaRun(true, true, true) + "\n\n"
            + "Mosca Imune ativa, integro: " + mosca.integro("lote6");
    }
}
