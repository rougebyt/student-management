package task3;

public class GraduateStudent extends Student {
    private String researchTopic;

    public GraduateStudent(int id, String name, double grade, String researchTopic) {
        super(id, name, grade);
        this.researchTopic = researchTopic;
    }

    public String getResearchTopic() {
        return researchTopic;
    }

    public void setResearchTopic(String researchTopic) {
        this.researchTopic = researchTopic;
    }

    @Override
    public void showRole() {
        System.out.println(getName() + " is a Graduate Student researching " + researchTopic);
    }
}
