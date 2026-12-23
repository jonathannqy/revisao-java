package collections;

public class Smartphone {
    private String marca;
    private int id;

    public Smartphone(String marca, int id){
        this.marca = marca;
        this.id = id;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((marca == null) ? 0 : marca.hashCode());
        result = prime * result + id;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Smartphone other = (Smartphone) obj;
        if (marca == null) {
            if (other.marca != null)
                return false;
        } else if (!marca.equals(other.marca))
            return false;
        if (id != other.id)
            return false;
        return true;
    }

    @Override
    public String toString(){
        return "Marca: " +this.marca + " | " + "ID: " + this.id;
    }
}
