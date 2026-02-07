using System;

public class Order
{
    public string ProductName { get; set; }
    public int Quantity { get; set; }
    public double Price { get; set; }
}

public class PriceCalculator
{
    public double Calculate(Order order)
    {
        return order.Quantity * order.Price * 0.9;
    }
}

public class PaymentProcessor
{
    public void Process(string details)
    {
        Console.WriteLine("Payment processed: " + details);
    }
}

public class EmailService
{
    public void Send(string email)
    {
        Console.WriteLine("Email sent to: " + email);
    }
}


// ====================
// OCP (Open/Closed)
// ====================

public interface ISalaryCalculator
{
    double Calculate(double baseSalary);
}

public class PermanentSalary : ISalaryCalculator
{
    public double Calculate(double baseSalary)
    {
        return baseSalary * 1.2;
    }
}

public class ContractSalary : ISalaryCalculator
{
    public double Calculate(double baseSalary)
    {
        return baseSalary * 1.1;
    }
}

public class InternSalary : ISalaryCalculator
{
    public double Calculate(double baseSalary)
    {
        return baseSalary * 0.8;
    }
}

public class Employee
{
    public string Name { get; set; }
    public double BaseSalary { get; set; }
    public ISalaryCalculator Calculator { get; set; }
}

public class SalaryService
{
    public double Calculate(Employee employee)
    {
        return employee.Calculator.Calculate(employee.BaseSalary);
    }
}


// ====================
// ISP (Interface Segregation)
// ====================

public interface IPrinter
{
    void Print(string content);
}

public interface IScanner
{
    void Scan(string content);
}

public interface IFax
{
    void Fax(string content);
}

public class AllInOnePrinter : IPrinter, IScanner, IFax
{
    public void Print(string content)
    {
        Console.WriteLine("Printing: " + content);
    }

    public void Scan(string content)
    {
        Console.WriteLine("Scanning: " + content);
    }

    public void Fax(string content)
    {
        Console.WriteLine("Faxing: " + content);
    }
}

public class BasicPrinter : IPrinter
{
    public void Print(string content)
    {
        Console.WriteLine("Printing: " + content);
    }
}


// ====================
// DIP (Dependency Inversion)
// ====================

public interface IMessageSender
{
    void Send(string message);
}

public class EmailSender : IMessageSender
{
    public void Send(string message)
    {
        Console.WriteLine("Email: " + message);
    }
}

public class SmsSender : IMessageSender
{
    public void Send(string message)
    {
        Console.WriteLine("SMS: " + message);
    }
}

public class NotificationService
{
    private readonly IMessageSender sender;

    public NotificationService(IMessageSender sender)
    {
        this.sender = sender;
    }

    public void SendNotification(string message)
    {
        sender.Send(message);
    }
}


// ====================
// MAIN (TEST)
// ====================

class Program
{
    static void Main()
    {
        Console.WriteLine("===== SRP =====");

        Order order = new Order
        {
            ProductName = "Laptop",
                    Quantity = 2,
                    Price = 500
        };

        PriceCalculator calculator = new PriceCalculator();
        double total = calculator.Calculate(order);

        PaymentProcessor payment = new PaymentProcessor();
        EmailService email = new EmailService();

        Console.WriteLine("Total: " + total);
        payment.Process("Visa Card");
        email.Send("user@mail.com");


        Console.WriteLine("\n===== OCP =====");

        Employee emp1 = new Employee
        {
            Name = "Ali",
                    BaseSalary = 200000,
                    Calculator = new PermanentSalary()
        };

        Employee emp2 = new Employee
        {
            Name = "Dana",
                    BaseSalary = 150000,
                    Calculator = new InternSalary()
        };

        SalaryService salaryService = new SalaryService();

        Console.WriteLine(emp1.Name + " salary: " +
                salaryService.Calculate(emp1));

        Console.WriteLine(emp2.Name + " salary: " +
                salaryService.Calculate(emp2));


        Console.WriteLine("\n===== ISP =====");

        IPrinter printer1 = new BasicPrinter();
        printer1.Print("Hello");

        AllInOnePrinter printer2 = new AllInOnePrinter();
        printer2.Print("Report");
        printer2.Scan("Document");
        printer2.Fax("Fax text");


        Console.WriteLine("\n===== DIP =====");

        IMessageSender emailSender = new EmailSender();
        NotificationService service1 =
                new NotificationService(emailSender);

        service1.SendNotification("Welcome!");

        IMessageSender smsSender = new SmsSender();
        NotificationService service2 =
                new NotificationService(smsSender);

        service2.SendNotification("Your code is ready!");
    }
}