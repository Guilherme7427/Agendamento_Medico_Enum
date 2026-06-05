package Agendamento_Medico.Entities;

import Agendamento_Medico.Enums.StatusDisponibilidade;

public class Horarios {
    private double[] horario;
    private String[] especialidadeDesejada;
    private StatusDisponibilidade[] horarioDisponivel;
    private double horarioAtual;
    private int especialistaAtual;

    public Horarios() {
        this.horario = new double[]{10.00, 12.30, 7.00, 8.00, 11.00};
        this.especialidadeDesejada = new String[]{"Dentista", "Psicologo", "Ortopedista", "Cardiologista", "Pediatra"};
        this.horarioDisponivel = new StatusDisponibilidade[]{
                StatusDisponibilidade.DISPONIVEL,
                StatusDisponibilidade.INDISPONIVEL,
                StatusDisponibilidade.INDISPONIVEL,
                StatusDisponibilidade.DISPONIVEL,
                StatusDisponibilidade.DISPONIVEL
        };
    }

    public boolean verificarHorarios(double h) {
        boolean temHorario = false;
        for (int i = 0; i < horario.length; i++) {
            if (h == horario[i]) {
                temHorario = true;
                horarioAtual = i;
                break;
            }
        }
        return temHorario;
    }

    public StatusDisponibilidade obterStatusHorario(double h) {
        return horarioDisponivel[(int) horarioAtual];
    }

    public StatusDisponibilidade obterStatusEspecialista(String esp) {
        for (int i = 0; i < especialidadeDesejada.length; i++) {
            if (especialidadeDesejada[i].equalsIgnoreCase(esp)) {
                especialistaAtual = i;
                return horarioDisponivel[i];
            }
        }
        return StatusDisponibilidade.INDISPONIVEL;
    }
}