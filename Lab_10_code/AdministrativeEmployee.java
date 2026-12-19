public class AdministrativeEmployee extends Employee {
    private String specification;

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }
    @Override
    public String toString() {
        return "AdministrativeEmployee{" +
                "ssNo=" + ssNo +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", specification='" + specification + '\'' +
                '}';
    }
}