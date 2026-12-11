import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String type = scanner.nextLine();

        System.out.println("=== Specific Catch ===");
        ExceptionAnalyzer.analyzeSpecific(type);
        System.out.println();
        System.out.println("=== Parent Catch ===");
        ExceptionAnalyzer.analyzeWithParent();
        System.out.println();
        System.out.println("=== Grandparent Catch ===");
        ExceptionAnalyzer.analyzeWithGrandparent();

        scanner.close();

        // TODO: Print "=== Specific Catch ===" and call ExceptionAnalyzer.analyzeSpecific(type)
        
        // TODO: Imprima uma linha em branco, depois "=== Parent Catch ===", depois chame ExceptionAnalyzer.analyzeWithParent()
        
        // TODO: Print a blank line, then "=== Grandparent Catch ===", then call ExceptionAnalyzer.analyzeWithGrandparent()
    }
}
