package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Consulta {

    private int id;
    private LocalDateTime dataHora;
    private String observacao;
    private StatusConsulta status;
    private Animal animal;
    private Veterinario veterinario;

    public Consulta(int id, LocalDateTime dataHora, String observacao, StatusConsulta status, Animal animal, Veterinario veterinario) {
        this.id = id;
        this.dataHora = dataHora;
        this.observacao = observacao;
        this.status = status;
        this.animal = animal;
        this.veterinario = veterinario;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public StatusConsulta getStatus() {
        return status;
    }

    public void setStatus(StatusConsulta

                                  status) {
        this.status = status;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    @Override
    public String toString() {
        return "===== CONSULTA ====="
                + "\nData: "
                + getDataHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                + "\nAnimal: "
                + getAnimal().getNome()
                + "\nTutor: "
                + getAnimal().getTutor().getNome()
                + "\nVeterinário: "
                + getVeterinario().getNome()
                + "\nStatus: "
                + getStatus()
                + "\nObservação: "
                + getObservacao()
                + "\n=======================";
    }
}
