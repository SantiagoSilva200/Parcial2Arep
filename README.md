### Solucion Parcial 2

En la realizacion del parcial, se creo un proxy, que sirve como Balanceador de Carga para enviar la informacion
a dos Backends distintos (MathServices1, MathServices2) usando el algoritmo de roundRobin 

En el proxy, en /resources/static, se encuentra el archivo HTML + JS del servidor. 

![1](C:/Users/santiago.silva-r/Downloads/Parcial2Arep/images/1.jpg)

Codigo del Proxy donde se evidencia la carga de los dos backends 


'''
@RestController
public class ProxyController {
    private int roundrob = 0;
    private static final String USER_AGENT = "Mozilla/5.0";

    @GetMapping("/linearSearch")
    public ResponseEntity<?> linearSearch(@RequestParam Integer value) throws IOException {
        String res= "";
        if (roundrob%2 == 0) {
            res = HttpConnection("http://ec2-34-228-44-145.compute-1.amazonaws.com:8080/linearSearch="+value);
            System.out.println("server 1: " + res);
        } else {
            res = HttpConnection("http://eec2-98-81-165-207.compute-1.amazonaws.com:8080/linearSearch?value="+value);
            System.out.println("server 2: " + res);
        }
        roundrob += 1;
        return ResponseEntity.ok(res);
    }

    @GetMapping("/binarySearch")
    public ResponseEntity<?> binarySearch(@RequestParam Integer value) throws IOException {
        String res= "";
        if (roundrob%2 == 0) {
            res = HttpConnection("http://ec2-34-228-44-145.compute-1.amazonaws.com:8080/linearSearch="+value);
            System.out.println("server 1: " + res);
        } else {
            res = HttpConnection("http://eec2-98-81-165-207.compute-1.amazonaws.com:8080/linearSearch?value="+value);
            System.out.println("server 2: " + res);
        }
        roundrob += 1;
        return ResponseEntity.ok(res);
    }
'''

Las dos instancias de MathServices y el Proxy desplegado en AWS

![2](C:/Users/santiago.silva-r/Downloads/Parcial2Arep/images/2.jpg)


Informacion del Proxy y las instancias, ademas del codigo para desplegar el proyecto a AWS

![3](C:/Users/santiago.silva-r/Downloads/Parcial2Arep/images/2.png)

Despliegue correcto del Proxy en AWS

![4](C:/Users/santiago.silva-r/Downloads/Parcial2Arep/images/2.png)


El servicio de MathService quedo incompleto, me falto terminar el algoritmo de Binary


