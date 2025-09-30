public class Main {
    public static void main(String[] args){

Byte edad = 25;
System.out.println("Byte edad =" + edad);
System.out.println("Byte MAX_VALUE = "+ Byte.MAX_VALUE);

Short anio = 2025;
System.out.println("\nShort año ="+ anio);
System.out.println("Short MIN_VALUE = "+ Short.MIN_VALUE );

Integer poblacionCiudad = 1_500_000;
System.out.println("\nInteger población ciudad" + poblacionCiudad );
System.out.println("Integer parseInt(\"123\") = " + Integer.parseInt("123"));
System.out.println("Integer toHexString(255) = " + Integer.toHexString(255));


Long poblacionMundial = 8_000_000_000L;
System.out.println("\nLong población mundial" + poblacionMundial );
System.out.println("Long compare(100L, 200L) = " + Long.compare(100L, 200L));

Float precio = 99.99f;
System.out.println("\nFloat precio " + precio);
System.out.println("Float isNaN(0.0f / 0.0f)" + Float.isNaN(0.0f / 0.0f));

Double pi = 3.141592653589793;
System.out.println("\nDouble pi" + pi);
System.out.println("Double valueOf(\"2.718\")=  "+ Double.valueOf("2.718"));


Character inicial = 'C';
System.out.println("\nCharacter inicial"+ inicial);
System.out.println("Character.isLetter('9')= " + Boolean.parseBoolean("fasle"));


System.out.println("\n=== Operaciones con wrappers===");

Integer x = 10;
Integer y = 20;

int suma = x+y;
System.out.println("Suma (x+y) =" + suma);

System.out.println("x.compareTo(y)= "+ x.compareTo(y));
System.out.println("x.equals(y)" + x.equals(y));

int numero = Integer.parseInt("1234");
System.out.println("Integer.parseInt(\"1234\")= "+ numero);

    }
}