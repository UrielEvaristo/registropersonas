import java.util.Scanner;
public class examen{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
char genero, continuar = 's';
int edad;
int contador = 0;
int hombres = 0;
int mujeres = 0;
int ninos = 0;


int adolescentes = 0;
int adultojoven = 0;
int adultos = 0;  
int terceraedad = 0;
do {
contador++;
System.out.println("registro número " + contador);
System.out.print("Ingrese el genero (h/m): ");
genero = sc.next().charAt(0);
      if (genero != 'h' && genero != 'm') {
System.out.println("genero invalido");
contador--;
continue;
}
     System.out.print("Ingrese tu edad: ");
      edad = sc.nextInt();
         if (edad <= 0) {
     System.out.println("tu edad es invalida");
 contador--;
 continue;
}
  if (genero == 'h') {
  hombres++;
 } else {
 mujeres++;
}

if (edad >= 1 && edad <= 15) {
ninos++;
          } else if (edad <= 20) {
     adolescentes++;
      } else if (edad <= 30) {
adultoJoven++;
      } else if (edad <= 60) {
     adultos++;
      } else {
     terceraEdad++;
}
System.out.print("¿quieres ingresar otro registro? (s/n): ");
continuar = sc.next().charAt(0);
} while (continuar == 's'){

System.out.println("total de registros: " + contador);
    System.out.println("hombres: " + hombres);
      System.out.println("mujeres: " + mujeres);
       System.out.println("niños (1-15): " + ninos);
       System.out.println("adolescentes (16-20): " + adolescentes);
      System.out.println("adulto joven (21-30): " + adultojoven);
       System.out.println("Adultos (31-60): " + adultos);
             System.out.println("tercera edad (60+): " + terceraedad);
}
}
}