package bites.examples;

class TenDayDiary implements GenericDiary{

    String[] entries = new String[10];

    @Override
    public void addEntry(String entry) {
        boolean continueSearch = true;
        int index = 0;
        while (continueSearch) {
            if (entries[index] == null) {
                entries[index] = entry;
                continueSearch = false;
            }
            else {
                index++;
            }
        }

    };

    @Override
    public void removeEntry(int entryIndex) {
        entries[entryIndex] = null;

    };

    @Override
    public String readEntry(int entryIndex){
        return entries[entryIndex];
    };


    public static void main(String[] args) {
        InfiniteDiary myDiary = new InfiniteDiary();
        myDiary.addEntry("I enjoyed making my lunch");
        myDiary.addEntry("I went for a walk and it was nice");
        System.out.println(myDiary.readEntry(1));
        myDiary.removeEntry(0);
    }
}
