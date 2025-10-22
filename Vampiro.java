public class Vampiro extends Personajes {

    private String transformacion;

    public Vampiro(String nombre, String skill, int nivel, String transformacion){

        super(nombre, skill, nivel);
        this.transformacion = transformacion;
    }

    @Override
    public void poder(){
        System.out.println(getNombre() + " se convierte en murciélago " + transformacion);
    }
}
