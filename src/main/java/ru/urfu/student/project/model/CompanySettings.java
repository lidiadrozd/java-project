package ru.urfu.student.project.model;

public record CompanySettings(
        String companyName,
        int maxBonusPercent,
        String city
) implements Comparable<CompanySettings> {

    public CompanySettings {
        if (maxBonusPercent < 0 || maxBonusPercent > 100)
            throw new IllegalArgumentException("процент бонуса должен быть 0..100");
    }

    @Override
    public int compareTo(CompanySettings other) {
        return Integer.compare(this.maxBonusPercent, other.maxBonusPercent());
    }
}