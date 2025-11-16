import java.util.*;

//SOME SMALL ERROR IN O/P IS COME CHECK FUNTION PROPERLY
public class ImplementationOfHM {
    static class HashMap<K,V> {//generic -> parameterised value ->means ami jani na je K(key) er type ki hobe int/bool/float it may be anything same for vale->so amra jekono type use korte pari
        private class Node { //this node is Hashmap er prottek array er modhye je LL ache tar
            K key; //K key means key te jei type pathabo sei type(K) e store hoye jabe
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n;//size
        private int N;
        private LinkedList<Node> buckets[]; //N = buckets.length ar bucket[] array er type is LL means bucket->HashMap / array of LL

        @SuppressWarnings("Unchecked") //-> if without this code run then don't write this(java er kichu version e eta likhte hoy abar kichu te eta na likhleo run kore)
        public HashMap() { //HashMap constructor by HashMap class
            this.N = 4;
            this.buckets = new LinkedList[4];
            for(int i=0; i<4; i++) {
                this.buckets[i] = new LinkedList<>();//jotokhonna ami ei LL ke create korbo tokhon akta khali array pore thakbe...ekhane 4 te indx e 4 te khali LL create(initialise) hoye jabe 
            }
        }

        private int hashFunction(K key) {
            int hc = key.hashCode(); //this hashCode function key er jonno akta hashCode return korbe which is a Integer value (bcz hashCode er return type int)
            return Math.abs(hc) % N; //Math.abs return absolute value means -ve value thakle +ve value kore debe -> hc jokono random value return korbe so seta ke size dara modulo korle 0 - size-1 er modhyei value pabo 
        }

        private int SearchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi]; //buckets arrays sob index er modhye 'bi' no. index er LL e store korbo
            int di = 0;
        //noe oi ll er opor loop chalabo
            for(int i=0; i<ll.size(); i++) {
                Node node = ll.get(i);
                if(node.key == key) {
                    return di;
                }
                di++;
            }
        //last obhi na pele return -1
            return -1;
        }
        
        //@SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node> oldBuck[] = buckets; //ager je bucket creat hoyechilo setake store korlam oldBuck[] e..
            buckets = new LinkedList[N*2]; //bucket size become double
            N = 2*N;
            for(int i=0; i<buckets.length; i++) {
                buckets[i] = new LinkedList<>();
            }

            //nodes -> add in bucket (purono bucket theke sob nodes ber kore notun bucket e put kore debo)
            for(int i=0; i<oldBuck.length; i++) {
                LinkedList<Node> ll = oldBuck[i];
                for(int j=0; j<ll.size(); j++) {
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }
        public void put(K key, V value) {//O(lamda) -> O(1)
            int bi = hashFunction(key); 
            int di = SearchInLL(key, bi); //di->data index , two possibilities are here 1.it can return valid index or age theke na thakle -> -1 return thakbe

            if(di != -1) { //if key exist in the LL
                Node node = buckets[bi].get(di); //buckets er bi indx e je LL ache tar di index e .get korbo
                node.value = value;
            } else { //if key not exist
                buckets[bi].add(new Node(key, value));
                n++; 
            }
        
        //now we check rehashing er time eseche na aseni
            double lamda = (double)n/N;
            if(lamda > 2.0) {
                rehash();
            }
        }

        public boolean containsKey(K key) {//O(1) -> this return kono key amar map er modhye ache na nei
            int bi = hashFunction(key); 
            int di = SearchInLL(key, bi); 

            if(di != -1) { //di er valid val pele
                return true;
            } else { //if di(data index) na pai then-
                return false;
            }
        }
    
        public V remove(K key) {
            int bi = hashFunction(key); //0 to 3
            int di = SearchInLL(key, bi); // valid; -1

            if(di != -1) {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            } else {
                return null;
            }
        }
        public V get(K key) {//O(1)
            int bi = hashFunction(key); //0 to 3
            int di = SearchInLL(key, bi); // valid; -1

            if(di != -1) {
                Node node = buckets[bi].get(di);
                return node.value;
            } else {
                return null;
            }
        }

        public ArrayList<K> keySet() { //all the keys stored in a arrayList and return it
            ArrayList<K> keys = new ArrayList<>();

            for(int i=0; i<buckets.length; i++) {
                LinkedList<Node> ll = buckets[i];
                for(Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty() {
            return n==0; //if no node are present then return true
        }
    }
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        ArrayList<String> keys = hm.keySet();
        for(String key : keys) {
            System.out.println(key);
        }

        System.out.println(hm.get("India"));
        System.out.println(hm.remove("India"));
        System.out.println(hm.get("India"));
    }
}
        


