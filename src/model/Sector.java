package model;

import java.util.Objects;
import java.util.UUID;

public class Sector {

    private final UUID id;
    private String code;
    private String description;

    public Sector(String code, String description) {
        this.id = UUID.randomUUID();
        this.setCode(code);
        this.setDescription(description);
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do setor não pode ser nulo ou vazio.");
        }

        this.code = code.trim().toUpperCase();
    }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("A descrição do setor não pode ser nula ou vazia.");
        }

        this.description = description;
    }

    @Override
    public String toString() {
        return "Setor[id=" + id + ", código='" + code + "', descrição= '" + description + "']";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Sector sector = (Sector) object;
        return Objects.equals(id, sector.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
