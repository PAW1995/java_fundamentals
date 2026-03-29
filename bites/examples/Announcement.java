package bites.examples;

class Announcement {
    public void celebration() {
        System.out.println("Congratulations! You can use two methods in a class.");

    }

    public void changeOfPlan() {
        System.out.println("Change of plan - get rid of the bunting.");
    }

    public void apology() {
        System.out.println("Very sorry, there are no more shrimp.");
    }

    public void politeNotice() {
        System.out.println("Would the owner of the 97 Ford Cortina please come to the front desk, your car is being towed.");
    }

    public void helpNeeded() {
        System.out.println("Help needed: will pay big monies, no experience required.");
    }

    public static void main(String[] args) {

        Announcement myAnnouncement = new Announcement();
        myAnnouncement.celebration();
        myAnnouncement.changeOfPlan();
        myAnnouncement.apology();
        myAnnouncement.politeNotice();
        myAnnouncement.helpNeeded();
    }
}
