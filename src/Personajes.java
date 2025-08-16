
abstract class Personaje {
    protected String nombre;
    protected int nivel;
    protected int puntosVida;

    public Personaje(String nombre, int nivel, int puntosVida) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosVida = puntosVida;
    }

    public void atacar() {
        System.out.println(nombre + " está atacando");
    }

    public void defender() {
        System.out.println(nombre + " se está defendiendo");
    }

    public void autocurar() {
        System.out.println(nombre + " se está curando");
    }

    public void moverse() {
        System.out.println(nombre + " se está moviendo");
    }

    public void saltar() {
        System.out.println(nombre + " saltó");
    }
}


class Guerrero extends Personaje {
    private int fuerza;

    public Guerrero(String nombre, int nivel, int puntosVida, int fuerza) {
        super(nombre, nivel, puntosVida);
        this.fuerza = fuerza;
    }

    public void usarFuerza() {
        System.out.println(nombre + " usa su fuerza de " + fuerza + " puntos");
    }
}


class Barbaro extends Guerrero {
    public Barbaro(String nombre, int nivel, int puntosVida, int fuerza) {
        super(nombre, nivel, puntosVida, fuerza);
    }

    public void provocarEnemigo() {
        System.out.println(nombre + " provoca al enemigo con gritos de guerra");
    }
}


class Arquero extends Personaje {
    private int rangoAtaque;

    public Arquero(String nombre, int nivel, int puntosVida, int rangoAtaque) {
        super(nombre, nivel, puntosVida);
        this.rangoAtaque = rangoAtaque;
    }

    public void atacarADistancia() {
        System.out.println(nombre + " ataca desde " + rangoAtaque + " metros de distancia");
    }
}


class Curandero extends Personaje {
    public Curandero(String nombre, int nivel, int puntosVida) {
        super(nombre, nivel, puntosVida);
    }

    public void curarAliados(int puntosCuracion) {
        System.out.println(nombre + " cura " + puntosCuracion + " puntos de vida a sus aliados");
    }

    public void crearPocion() {
        System.out.println(nombre + " crea una poción curativa");
    }
}


class Mago extends Personaje {
    private String habilidadEspecial;

    public Mago(String nombre, int nivel, int puntosVida, String habilidadEspecial) {
        super(nombre, nivel, puntosVida);
        this.habilidadEspecial = habilidadEspecial;
    }

    public void usarHabilidadEspecial() {
        System.out.println(nombre + " usa su habilidad especial: " + habilidadEspecial);
    }

    public void invocarTropa() {
        System.out.println(nombre + " invoca una tropa de apoyo");
    }
}


class Hechicero extends Mago {
    public Hechicero(String nombre, int nivel, int puntosVida, String habilidadEspecial) {
        super(nombre, nivel, puntosVida, habilidadEspecial);
    }

    public void congelarEnemigo() {
        System.out.println(nombre + " congela al enemigo con un hechizo de hielo");
    }
}


public class Personajes {
    public static void main(String[] args) {

        Guerrero guerrero = new Guerrero("Conan", 10, 100, 15);
        Barbaro barbaro = new Barbaro("Garrosh", 12, 120, 18);
        Arquero arquero = new Arquero("Legolas", 8, 80, 30);
        Curandero curandero = new Curandero("Mercy", 7, 70);
        Mago mago = new Mago("Gandalf", 15, 90, "Bola de Fuego");
        Hechicero hechicero = new Hechicero("Jaina", 14, 85, "Tormenta de Escarcha");


        System.out.println("=== Guerrero ===");
        guerrero.atacar();
        guerrero.usarFuerza();

        System.out.println("\n=== Bárbaro ===");
        barbaro.defender();
        barbaro.provocarEnemigo();

        System.out.println("\n=== Arquero ===");
        arquero.moverse();
        arquero.atacarADistancia();

        System.out.println("\n=== Curandero ===");
        curandero.autocurar();
        curandero.curarAliados(25);
        curandero.crearPocion();

        System.out.println("\n=== Mago ===");
        mago.usarHabilidadEspecial();
        mago.invocarTropa();

        System.out.println("\n=== Hechicero ===");
        hechicero.congelarEnemigo();
        hechicero.usarHabilidadEspecial();
    }
}