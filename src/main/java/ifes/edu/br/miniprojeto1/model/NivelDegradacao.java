package ifes.edu.br.miniprojeto1.model;

import lombok.Getter;

import java.util.Arrays;

public enum NivelDegradacao {
    LEVE(1, "Leve"),
    MODERADA(2, "Moderada"),
    PERDA_TOTAL(3, "Perda Total");
    @Getter
    private final int nivel;
    @Getter
    private final String descricao;

    NivelDegradacao(int nivel, String descricao) {
        this.nivel = nivel;
        this.descricao = descricao;
    }


    public static NivelDegradacao porNivel(int nivel) {
        return Arrays.stream(values())
                .filter(item -> item.getNivel() == nivel)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Nível de degradação inválido: " + nivel));
    }
}
