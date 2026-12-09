/**
 * Unit 3 review: the Hiker class supplied by the worksheet.
 * Read Unit3Review.java for questions 1-15, 18 and 19.
 * Question 16 asks you to write equals(Hiker other) below.
 */
public class Hiker {
    private static int hikerCount = 0;
    private String name;
    private int miles;
    private Hiker partner;

    public Hiker(String n, int m) {
        name = n;
        miles = 0;
        setMiles(m);
        partner = null;
        hikerCount++;
    }

    public Hiker(Hiker other) {
        name = other.name;
        miles = other.miles;
        partner = null;
        hikerCount++;
    }

    public void setMiles(int m) {
        if (m >= 0 && m <= 500) {
            miles = m;
        }
    }

    public void hike(int m) {
        if (m > 0) {
            setMiles(miles + m);
        }
    }

    public String getName() { return name; }
    public int getMiles() { return miles; }
    public void setPartner(Hiker p) { partner = p; }
    public Hiker getPartner() { return partner; }
    public static int getHikerCount() { return hikerCount; }
    private boolean isRested() { return miles < 100; }

    // Additional method supplied by question 9.
    public void cheerOn(Hiker other) {
        other.hike(5);
        other = new Hiker("Fan", 0);
        other.hike(5);
    }

    // Question 13: diagnose and fix this method so it resets this hiker's miles.
    public void resetMiles() {
        int miles = 0;
    }

    // Question 14: this is the worksheet's alternative setPartner, renamed so
    // that questions 1-12 can still use the original method above. Fix it.
    public void setPartnerPractice(Hiker partner) {
        partner = partner;
    }

    // Question 15: diagnose and fix the comparison of two hikers' names.
    public boolean sameName(Hiker other) {
        return name == other.name;
    }

    // Question 16: return true when the other hiker has the same name and miles.
    // This is the worksheet's equals(Hiker) overload, not equals(Object).
    public boolean equals(Hiker other) {
        throw new UnsupportedOperationException("TODO: question 16");
    }
}
