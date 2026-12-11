class ExceptionAnalyzer {
    
    // TODO: Implementar analyzeSpecific(String type)
    // Chame ExceptionThrower.triggerRuntime(type) em um bloco try
    // Use separate catch blocks for NullPointerException, ArrayIndexOutOfBoundsException, IllegalArgumentException
    // Imprima: "Caught specific: [exception class simple name]"
    // Print: "Message: [exception message]"
    // Dica: Use e.getClass().getSimpleName() e e.getMessage()
    public static void analyzeSpecific(String type) {
        try {
            ExceptionThrower.triggerRuntime(type);
        } catch (NullPointerException e){
            System.out.println("Caught specific: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Caught specific: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
        } catch (IllegalArgumentException e){
            System.out.println("Caught specific: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
        }
        // TODO: Implementar este método
    }
    
    // TODO: Implementar analyzeWithParent()
    // Chame ExceptionThrower.triggerArithmetic() em um bloco try
    // Catch using RuntimeException (the parent type)
    // Print: "Caught via parent: RuntimeException"
    // Imprima: "Actual type: [exception class simple name]"
    public static void analyzeWithParent() {
        try {
            ExceptionThrower.triggerArithmetic();
        } catch (RuntimeException e){
            System.out.println("Caught via parent: RuntimeException");
            System.out.println("Actual type: " + e.getClass().getSimpleName());
        }
        // TODO: Implementar este método
    }
    
    // TODO: Implementar analyzeWithGrandparent()
    // Chame ExceptionThrower.triggerGeneric() em um bloco try
    // Capture usando Exception (mais alto na hierarquia)
    // Print: "Caught via grandparent: Exception"
    // Imprima: "Actual type: [exception class simple name]"
    public static void analyzeWithGrandparent() {
        try {
            ExceptionThrower.triggerGeneric();
        } catch (Exception e){
            System.out.println("Caught via grandparent: Exception");
            System.out.println("Actual type: " + e.getClass().getSimpleName());
        }
        // TODO: Implementar este método
    }
}
