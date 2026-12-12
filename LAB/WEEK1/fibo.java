class fibo {
public static void main(){
int t1 = 0;
int t2 = 1;
int n;
int m = 10;
System.out.println("The Fibonacci series of " + m + " terms");
for(int i = 1; i <= m ; ++i){
System.out.println(t1);
n = t1 + t2;
t1 = t2;
t2 = n;
}

}

}
