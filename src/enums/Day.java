package enums;

import java.util.EnumSet;

class EnumEx{
    public enum Day {
        Monday,Tuesday,Wednesday,Thursday,Friday,Saturday,Sunday;
    }
}


class Main{
    public static void main(String[] args) {
        EnumSet<EnumEx.Day> ex = EnumSet.of(EnumEx.Day.Saturday, EnumEx.Day.Sunday);

        for(EnumEx.Day day : ex){
            System.out.println("Weekend is " + day);
        }
    }
}