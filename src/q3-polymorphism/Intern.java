// Name: Princess Archer | ID: 22437810 | Q3
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0); // Fixed stipend of GHS 1,200
    }

    @Override
    public String getRole() { return "Intern"; }
}