package ua.h01ysh.f1_top_racers_report;
import ua.h01ysh.f1_top_racers_report.resultprinting.ResultPrinterr;

public class App {
    public static void main(String[] args) throws Exception {

        String report = ResultPrinterr.print();
        System.out.println(report);
    }
}
