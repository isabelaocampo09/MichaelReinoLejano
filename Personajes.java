public abstract class Personajes { //abstract = plantilla base y debe ser completada por otra clase

    private String nombre;
    private String skill;
    private int nivel;
    
    public Personajes(String nombre, String skill, int nivel){
        this.nombre = nombre;
        this.skill = skill;
        this.nivel = nivel;
    }

    public String getMostrarInfo(){
        return(" Info Personaje \nNombre: " + this.nombre +  "\nSkill: " + this.skill +  "\nNivel: " + this.nivel);
    }

    public String getNombre(){
        return nombre;
    }

    public String getSkill(){
        return skill;
    }

    public int getNivel(){
        return nivel;
    }

    public void aumentarNivel(){
        nivel++;
    }

    public abstract void poder(); 

}
