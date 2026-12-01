void main() {
    Scanner input = new Scanner(System.in);
//Q-1:
System.out.println("Enter a three numbers: ");
int n1 = input.nextInt();
int n2 = input.nextInt();
int n3 = input.nextInt();
if(n1 > n2 && n1 > n3){
    System.out.println(n1 + " Is the largest number.");
}
if (n2 > n1 && n2 > n3){
    System.out.println(n2 + " Is the largest number.");
}
else if(n3 >n1 && n3>n2 )
{
    System.out.println(n3 + " Is the largest number.");
}
//Q-2:
System.out.println("Enter an text: ");
String text =input.nextLine();
System.out.println("Enter a number: ");
int number = input.nextInt();
System.out.println(text.charAt(number));

//Q-3:
    System.out.println("Enter a number: ");
    int numbers = input.nextInt();
    int sum = 0;
    for(int i = 0 ;i < numbers ;i++){
        System.out.println("Enter number:");
        numbers = input.nextInt();
        sum = sum+numbers;
}
    System.out.println(sum);


//Q-4:
    int[] array ={10,-21,30,31,-25};
for(int i = 0 ; i<= array.length-1;i++){
    if(array[i]>0){
        System.out.println(array[i]+" positive number");
    }
    else if (array[i]<0){
        System.out.println(array[i]+" negative number");
    }
}

//Q-5:
    String[] array2 = {"Tuwaiq", "Bootcamp", "Student", "Java"};
    for (int i = 0; i <= array2.length-1; i++) {
            for(int n =array2.length-1 ;n <array2.length;n++){
            System.out.println(array2[n]);
            }

        }

}
