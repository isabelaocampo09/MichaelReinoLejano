public class Princesa extends Personajes {

    private String voz;

    public Princesa(String nombre, String skill, int nivel, String voz){

        super(nombre, skill, nivel);
        this.voz = voz;
    }

    @Override
    public void poder(){
        System.out.println(getNombre() + " hipnotiza con la voz " + voz);
    }
}
