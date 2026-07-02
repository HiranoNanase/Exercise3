import java.util.Random;
import java.util.Scanner;

public class HeadsorTails {
public static void main(String[] args) {
Random random = new Random();
Scanner scanner = new Scanner(System.in);

int heads =0;
int tails = 0;

System.out.println("Who are you?");
System.out.print("> ");
String name = scanner.nextLine();

System.out.println("Hello, " + name + "!");

System.out.println("Tossing a coin...");

for(int i = 1; i <= 3; i++) {
if(random.nextBoolean()) {
System.out.println("Round " + i + ": Heads");
heads++;
} else {
System.out.println("Round " + i + ": Tails");
tails++;
}
}
System.out.println("Heads: " + heads + ", Tails: " + tails);

if (heads > tails) {
System.out.println(name + " won!");
} else {
System.out.println(name + " lost!");
}
}
}
