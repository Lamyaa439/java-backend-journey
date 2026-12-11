// program that reads the bill total, number of people, and
// tip percentage, then calculates what each person owns
void main() {
    IO.println("==== Bill Splitting Calculator ====");
    IO.println();

    // read from the user the bill total
    String billTotal = IO.readln("Enter the bill total: ");
    String numberOfPeople = IO.readln("Enter the number of people: ");
    String tipPercentage = IO.readln("Enter the tip percentage: ");

    // convert String to int/double
    double bill = Double.parseDouble(billTotal);
    int people = Integer.parseInt(numberOfPeople);
    double tip = Double.parseDouble(tipPercentage);

    // calculate bill + tip
    double percent = tip / 100;
    double billProductByTip = bill * percent;
    double finalBill = bill + billProductByTip;

    // final bill divide in number of people
    double divideBill = finalBill / people;

    // Bill Summary information
    IO.println();
    IO.println("--- Bill Summary ---");
    IO.println("Bill total:      $" + bill);
    IO.println("Tip (" + tip + "%):      $" + String.format("%.2f" ,billProductByTip) );
    IO.println("Grand total:      $" + String.format("%.2f" ,finalBill));
    IO.println("Number of people: " + people);
    IO.println("Each person owns: $" + String.format("%.2f", divideBill));

    // Integer Division Gotcha
    int billAsInt = (int) finalBill;
    int finalBillAsInt = billAsInt / people;
    IO.println();
    IO.println("--- Integer Division Gotcha ---");
    IO.println("Bill as int:     " + finalBillAsInt + " (decimal part lost!)");
}