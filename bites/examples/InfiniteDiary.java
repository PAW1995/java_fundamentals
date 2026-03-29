package bites.examples;

import java.util.ArrayList;

class InfiniteDiary implements GenericDiary {

    ArrayList<String> entries = new ArrayList<String>();

    @Override
    public void addEntry(String entry) {
        this.entries.add(entry);
    };

    @Override
    public void removeEntry(int entryIndex) {
        this.entries.remove(entryIndex);

    };

    @Override
    public String readEntry(int entryIndex){
        return this.entries.get(entryIndex);
    };

    public static void main(String[] args) {
        InfiniteDiary myDiary = new InfiniteDiary();
        myDiary.addEntry("I enjoyed making my lunch");
        myDiary.addEntry("I went for a walk and it was nice");
        System.out.println(myDiary.readEntry(0));
        myDiary.removeEntry(1);
    }
}
