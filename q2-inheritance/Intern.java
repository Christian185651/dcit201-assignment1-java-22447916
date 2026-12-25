//inheritance ,transport fares GBLI CHRISTIAN TETTEH 22447916
class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
