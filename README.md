### Solucion Parcial 2

En la realizacion del parcial, se creo un proxy, que sirve como Balanceador de Carga para enviar la informacion
a dos Backends distintos (MathServices1, MathServices2) usando el algoritmo de roundRobin 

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

