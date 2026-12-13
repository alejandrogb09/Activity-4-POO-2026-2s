package poo.activity4.logic;

import java.util.Scanner;

public class ProgrammingMarathonTeam {

    public static final int MIN_TEAM_SIZE = 2;
    public static final int MAX_TEAM_SIZE = 3;
    public static final int MAX_FIELD_LENGTH = 20;

    private String teamName;
    private String university;
    private String programmingLanguage;
    private Programmer[] programmers;
    private int teamSize;

    public ProgrammingMarathonTeam(String teamName, String university, String programmingLanguage) {
        this.teamName = teamName;
        this.university = university;
        this.programmingLanguage = programmingLanguage;
        this.programmers = new Programmer[MAX_TEAM_SIZE];
        this.teamSize = 0;
    }

    public boolean isFull() {
        return teamSize == programmers.length;
    }

    public boolean hasMinimumMembers() {
        return teamSize >= MIN_TEAM_SIZE;
    }

    public void addProgrammer(Programmer programmer) throws Exception {
        if (isFull()) {
            throw new Exception("The team is full. Could not add programmer.");
        }
        programmers[teamSize] = programmer;
        teamSize++;
    }

    public static void validateField(String field) throws Exception {
        if (field == null || field.isBlank()) {
            throw new Exception("Field cannot be empty.");
        }
        for (int i = 0; i < field.length(); i++) {
            char currentChar = field.charAt(i);
            if (Character.isDigit(currentChar)) {
                throw new Exception("The name cannot contain digits.");
            }
        }
        if (field.length() > MAX_FIELD_LENGTH) {
            throw new Exception("Length must not exceed 20 characters.");
        }
    }

    public String getTeamSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Team name: ").append(teamName).append(System.lineSeparator());
        sb.append("University: ").append(university).append(System.lineSeparator());
        sb.append("Programming language: ").append(programmingLanguage).append(System.lineSeparator());
        sb.append("Registered programmers (").append(teamSize).append("/").append(MAX_TEAM_SIZE).append("):")
                .append(System.lineSeparator());
        for (int i = 0; i < teamSize; i++) {
            sb.append("  ").append(i + 1).append(". ").append(programmers[i]).append(System.lineSeparator());
        }
        return sb.toString();
    }

    public String getTeamName() {
        return teamName;
    }

    public String getUniversity() {
        return university;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Team name = ");
        String teamName = scanner.next();

        System.out.print("University = ");
        String university = scanner.next();

        System.out.print("Programming language = ");
        String language = scanner.next();

        ProgrammingMarathonTeam team = new ProgrammingMarathonTeam(teamName, university, language);
        System.out.println("Team members data:");

        for (int i = 0; i < MAX_TEAM_SIZE; i++) {
            System.out.print("Member first name = ");
            String firstName = scanner.next();
            validateField(firstName);

            System.out.print("Member last name = ");
            String lastName = scanner.next();
            validateField(lastName);

            Programmer programmer = new Programmer(firstName, lastName);
            team.addProgrammer(programmer);
        }

        System.out.println(team.getTeamSummary());
        scanner.close();
    }
}