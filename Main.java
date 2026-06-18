package Actividad7_Rodriguez;


public class Main {

	public static void main(String[] args) {
		
		Manga manga1 = new Manga ();
		
		manga1.setTitulo("Dragon bolseta");
		manga1.setAutor("Akira yama");
		manga1.setIlustrador("Tao Pai Pai");
		manga1.setEjemplares(2);
		manga1.setTomo(4);
		
		Manga manga2 = new Manga ();
		
		manga2.setTitulo("Pokemom");
		manga2.setAutor("jijeo");
		manga2.setIlustrador("Marrano");
		manga2.setEjemplares(4);
		manga2.setTomo(7);
		
		AudioLibro AudLib1 = new AudioLibro();

		AudLib1.setTitulo("Alibaba y los 40 jijones ");
		AudLib1.setAutor("Mani");
		AudLib1.setEjemplares(8);
		AudLib1.setDuracion(60);
		AudLib1.setNarrador("Dallas");

		AudioLibro AudLib2 = new AudioLibro();

		AudLib2.setTitulo("Why shoot a butler?");
		AudLib2.setAutor("Huaquipa");
		AudLib2.setEjemplares(3);
		AudLib2.setDuracion(60);
		AudLib2.setNarrador("Mario Castañeda");
		
		
		System.err.println("-----MANGA 1------\n");
		manga1.prestamo();
		manga1.MostrarDatos();
		manga1.Devolucion();
		manga1.prestamo();
		manga1.prestamo();
		manga1.MostrarDatos();
		
		System.err.println("-----MANGA 2------\n");
		manga2.prestamo();
		manga2.MostrarDatos();
		manga2.Devolucion();
		manga2.prestamo();
		manga2.prestamo();
		manga2.MostrarDatos();
		
		
		System.err.println("-----Audio Libro 1------\n");
		AudLib1.prestamo();
		AudLib1.prestamo();
		AudLib1.MostrarDatos();
		AudLib1.Devolucion();
		AudLib1.prestamo();
		AudLib1.prestamo();

		AudLib1.MostrarDatos();
		
		System.err.println("-----Audio Libro 2------\n");
		AudLib2.prestamo();
		AudLib2.MostrarDatos();
		AudLib2.Devolucion();
		AudLib2.prestamo();
		AudLib2.prestamo();
		AudLib2.MostrarDatos();
		
		

		
		

	
		
		
		
		
	}

}
