package ap014_sobrecarga_de_metodos;
public class Calculadora{

  //Java5+
  public void m(int... a){

  }
  public void m(int a){

  }
  
  // public int somar(int a, int b){
  //   return a + b;
  // }

  // public double somar(int a, int b){
  //   return a + b;
  // }



  // public int somar(int x, int y){
  //   return x + y;
  // }

  // public int dividir(int divisor, int dividendo){
  //   return dividendo / divisor;
  // }
}
// public class Calculadora {
//   public int somar(int a, int b){
//     return a + b;
//   }

//   public int somar(int... vetor){ //varargs Java5+
//     int ac = 0;
//     //for each enhanced for Java5+
//     for (int aux : vetor){
//       ac += aux;  
//     }
//     return ac;
//   }

//   // public int somar(int a, int b, int c){
//   //   return a + b + c;
//   // }

//   // public int somar(int a, int b, int c, int d){
//   //   return a + b + c + d;
//   // }

//   // public int somar(int a, int b, int c, int d, int e){
//   //   return a + b + c + d + e;
//   // }



//   public double somar(double a, double b){
//     return a + b;
//   }

//   public int somar(String a, String b){
//     return Integer.parseInt(a) + Integer.parseInt(b);  
//   }

//   public int somar(int a, String b){
//     return a + Integer.parseInt(b);
//   }

//   public int somar (String s, int a){
//     //não pode usar o operador +
//     return this.somar(a, s);
//   }
// }
