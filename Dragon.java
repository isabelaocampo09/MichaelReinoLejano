public class Dragon extends Personajes{
    
    private String fuego;

    public Dragon(String nombre, String skill, int nivel, String fuego){
        super(nombre, skill, nivel);
        this.fuego = fuego;
    }

    @Override
    public void poder(){
        System.out.println(getNombre() + " lanza fuego por la boca " + fuego);
    }
}

