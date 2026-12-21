package com.Excptn;

public class VoterRegistration {

    int Voterid;
    String name;
    int age;

    public VoterRegistration(int Voterid, String name, int age) {
        this.age = age;
        this.name = name;
        this.Voterid = Voterid;
    }

    public void voterid() {

        if (String.valueOf(Voterid).length() != 6) {
            throw new InvalidVoterIdException("Invalid Voter ID Exception");
        }
        

        if (age < 18) {
            throw new MinimumAgeException("Minimum age exception");
        }

        if (name == null) {
            throw new NullPointerException("Null pointer exception");
        }

        System.out.println("Your voter ID is successfully captured");
    }

    public static void main(String[] args) {

        VoterRegistration v1 =
            new VoterRegistration(123456, "rakhii", 21);

        v1.voterid();
    }
}
