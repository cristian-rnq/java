package org.example.poo.pojos.exemun;

public class PersonMain {
    public static void main(String[] args) {
        Person persona = new Person("daniel","ronq",CivilState.casado,"0287245t",25);
        System.out.println(persona);

        persona.hellowPerson();
        persona.goodBye();
    }
}
