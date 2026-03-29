package bites.examples;

public class ReadingList {
    String[] unread = new String[4];


    public static void main(String[] args) {
        ReadingList readingList = new ReadingList();
        readingList.add("Beyond Good and Evil");
        readingList.add("Dante's Inferno");
        for(Integer i=0; i<4; i++) {
            System.out.println(readingList.unread[i]);
        }
    }

    public void add(String bookTitle) {
        Boolean continueSearch = true;
        Integer index = 0;
        while(continueSearch) {
            if(unread[index] == null) {
                unread[index] = bookTitle;
                continueSearch = false;
            }
            else {
                index++;
            }
        }
    }



}
