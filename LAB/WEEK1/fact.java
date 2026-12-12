class fact {
public static void main (){
int n = 5;
int i = 1;
int fact = 1;

while(i <= n){
fact = fact * i;
i++;
}

System.out.println("The Factorial of " + n + " is " + fact);
}
}