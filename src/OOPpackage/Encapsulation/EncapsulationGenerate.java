package OOPpackage.Encapsulation;

public class EncapsulationGenerate {
    private int id;
    private String name;
    private String framework;

    public EncapsulationGenerate() {
    }

    public EncapsulationGenerate(int id, String name, String framework) {
        this.id = id;
        this.name = name;
        this.framework = framework;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFramework() {
        return framework;
    }

    public void setFramework(String framework) {
        this.framework = framework;
    }

    @Override
    public String toString() {
        return "EncapsulationGenerate{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", framework='" + framework + '\'' +
                '}';
    }
}
