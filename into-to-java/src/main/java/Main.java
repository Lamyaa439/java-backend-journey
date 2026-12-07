// Environment Check
void main() {
int firstLap = 62;
int secondLap = 59;

int averageWrong = (firstLap + secondLap)/2;
double averageRight = (firstLap + secondLap)/ 2.0;

IO.println(averageWrong);
IO.println(averageRight);

IO.println("------------------------------------");

String userInput = "62.4";

double lapTime = Double.parseDouble(userInput);
double doubled = lapTime * 2;

String display = String.format("%.2f", doubled);

IO.println(display);
}