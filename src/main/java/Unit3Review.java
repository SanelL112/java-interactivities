/*
 * UNIT 3 REVIEW - QUESTIONS 1-15, 18 AND 19
 * The provided Hiker class is in Hiker.java. Write your answers in comments
 * here. The code snippets below are comments so that invalid examples do not
 * break the project. Use main() as a scratchpad to try an example after you
 * make a prediction. Questions 9 and 12 assume each snippet is a fresh run,
 * so their static hiker count starts at zero.
 *
 * 1-4: In another class, assume Hiker h = new Hiker("Ana", 12); has run.
 * Does each line compile? Explain any that do not.
 * 1. h.miles = 20;
 *    Answer:
 * 2. Hiker d = new Hiker("Bo");
 *    Answer:
 * 3. Hiker c = new Hiker(h);
 *    Answer:
 * 4. System.out.println(h.hike(5));
 *    Answer:
 *
 * 5-6: If each method were added inside Hiker, would it compile? Explain.
 * 5. public static int getMilesStatic() { return miles; }
 *    Answer:
 * 6. public boolean fartherThan(Hiker other) { return miles > other.miles; }
 *    Answer:
 *
 * 7-12: Predict exactly what each independent program prints.
 * 7. Hiker a = new Hiker("Cam", 600);
 *    System.out.println(a.getMiles());
 *    a.hike(30); a.setMiles(-4);
 *    System.out.println(a.getMiles());
 *    Answer:
 *
 * 8. Hiker a = new Hiker("Dot", 480);
 *    a.hike(15); System.out.println(a.getMiles());
 *    a.hike(10); System.out.println(a.getMiles());
 *    Answer:
 *
 * 9. Use the cheerOn method supplied in Hiker.java.
 *    Hiker x = new Hiker("Dee", 20);
 *    Hiker y = new Hiker("Eli", 40);
 *    x.cheerOn(y);
 *    System.out.println(y.getMiles());
 *    System.out.println(Hiker.getHikerCount());
 *    Answer:
 *
 * 10. Hiker x = new Hiker("Gil", 15);
 *     Hiker y = new Hiker("Hana", 60);
 *     x.setPartner(y); x.getPartner().hike(10);
 *     System.out.println(y.getMiles());
 *     System.out.println(x.getPartner() == y);
 *     Answer:
 *
 * 11. Hiker p = new Hiker("Fay", 50);
 *     Hiker q = p; Hiker r = new Hiker(p); p.hike(25);
 *     System.out.println(q.getMiles() + " " + r.getMiles());
 *     Answer:
 *
 * 12. Hiker a = new Hiker("Ida", 10);
 *     a.setPartner(new Hiker("Jo", 3));
 *     Hiker b = new Hiker(a); Hiker c = b;
 *     System.out.println(b.getPartner() == null);
 *     System.out.println(Hiker.getHikerCount());
 *     Answer:
 *
 * 13-15: For each buggy method in Hiker.java, explain whether the issue is
 * a compile error or wrong behavior, then fix it. The alternative method in
 * question 14 is named setPartnerPractice to preserve the original method.
 * Run HikerTest to check your fixes and question 16.
 * 13. resetMiles():
 * 14. setPartnerPractice(Hiker partner):
 * 15. sameName(Hiker other):
 *
 * 16: Complete equals(Hiker other) in Hiker.java. It should compare both
 * the name and miles. Run HikerTest to check it.
 *
 * 17: Complete the Rope class in Rope.java and run RopeTest.
 *
 * 18: A city rents electric bikes. Each has an ID, battery level, and rental
 * status. Riders rent and return bikes; staff charge them. List suitable
 * instance variables and methods for an EBike class. This is an open-ended
 * design question, so there is no single JUnit test for your answer.
 * Instance variables:
 * Methods:
 *
 * 19: A student wants to use part of an open-source trail-map program in a
 * class project. What should they check and do before using the code?
 * Answer:
 */
public class Unit3Review {
    public static void main(String[] args) {
        // Optional scratchpad: try one question at a time here, after predicting.
    }
}
