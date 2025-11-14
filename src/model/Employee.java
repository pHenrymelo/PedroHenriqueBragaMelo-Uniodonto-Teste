package model;

import java.time.LocalDate;
import java.util.*;

public class Employee {

    private final UUID id;
    private String name;
    private LocalDate bornDate;
    private Integer enrollment;
    private Sector sector;
    private final List<Dependent> dependents = new ArrayList<>();

    public Employee(String name, LocalDate bornDate, Integer enrollment, Sector sector, List<Dependent> initialDependents) {
        this.id = UUID.randomUUID();
        this.setName(name);
        this.setBornDate(bornDate);
        this.setEnrollment(enrollment);
        this.setSector(sector);
        this.setDependents(initialDependents);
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

    public Integer getEnrollment() {
        return enrollment;
    }

    public Sector getSector() {
        return sector;
    }

    public List<Dependent> getDependents() {
        return Collections.unmodifiableList(this.dependents);
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do funcionário não pode ser nulo ou vazio.");
        }
        if (name.length() < 2) {
            throw new IllegalArgumentException("O nome do funcionário deve conter pelo menos 2 caracteres");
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

    public void setEnrollment(Integer enrollment) {
        if (enrollment == null) {
            throw new IllegalArgumentException("A matrícula não pode ser nula.");
        }
        if (enrollment <= 0) {
            throw new IllegalArgumentException("A matrícula deve ser um numero positivo.");
        }

        this.enrollment = enrollment;
    }

    public void setSector(Sector sector) {
        if (sector == null) {
            throw new IllegalArgumentException("O setor não pode ser nulo. Todo funcionário deve estar alocado em um setor.");
        }

        this.sector = sector;
    }

    private void setDependents(List<Dependent> dependents) {
        this.dependents.clear();
        if (dependents != null) {
            this.dependents.addAll(dependents);
        }
    }

    public void addDependent(Dependent dependent) {
        if (dependent == null) {
            throw new IllegalArgumentException("Não é possível adicionar um dependente nulo.");
        }
        this.dependents.add(dependent);
    }

    public void removeDependent(Dependent dependent) {
        if (dependent == null) {
            throw new IllegalArgumentException("Especifique o dependente que deseja remover.");
        }
        this.dependents.remove(dependent);
    }

    @Override
    public String toString() {
        return "Funcionário[id=" + id + ", matricula= " + enrollment + ", nome=" + name +
                ", setor=" + (sector != null ? sector.getCode() : "null") +
                ", dependentes=" + dependents.size() + "]";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Employee employee = (Employee) object;
        return Objects.equals(enrollment, employee.enrollment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enrollment);
    }
}
