package model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Dependent {

    private final UUID id;
    private String name;
    private LocalDate bornDate;

    public Dependent(String name, LocalDate bornDate) {
        this.id = UUID.randomUUID();
        this.setName(name);
        this.setBornDate(bornDate);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBornDate() {
        return bornDate;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do dependente não pode ser nulo ou vazio.");
        }
        if (name.length() < 2) {
            throw new IllegalArgumentException("O nome do dependente deve conter pelo menos 2 caracteres");
        }

        this.name = name;
    }

    public void setBornDate(LocalDate bornDate) {
        if (bornDate == null) {
            throw new IllegalArgumentException("A data de nascimento não pode ser nula.");
        }
        if (bornDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data de nascimento não pode ser uma data futura.");
        }

        this.bornDate = bornDate;
    }

    @Override
    public String toString() {
        return "Dependente[id=" + id + ", nome='" + name + "', nascido em=" + bornDate + "]";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Dependent dependent = (Dependent) object;
        return Objects.equals(id, dependent.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
