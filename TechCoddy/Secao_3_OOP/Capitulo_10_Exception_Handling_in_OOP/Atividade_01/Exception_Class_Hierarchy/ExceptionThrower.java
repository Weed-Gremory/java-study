class ExceptionThrower {
    
    // TODO: Implementar triggerRuntime(String type)
    // If type is "null", throw NullPointerException with message "Null value encountered"
    // If type is "index", throw ArrayIndexOutOfBoundsException with message "Invalid index"
    // If type is "argument", throw IllegalArgumentException with message "Bad argument"
    public static void triggerRuntime(String type) {
        if (type.equalsIgnoreCase("null")){
           throw new NullPointerException("Null value encountered"); 
        } else if (type.equalsIgnoreCase("index")) {
            throw new ArrayIndexOutOfBoundsException("Invalid index");
        } else if (type.equalsIgnoreCase("argument")){
            throw new IllegalArgumentException("Bad argument");
        }
        // TODO: Implementar este método
    }
    
    // TODO: Implementar triggerArithmetic()
    // Throw an ArithmeticException with message "Division error"
    public static void triggerArithmetic() {
        throw new ArithmeticException("Division error");
        // TODO: Implementar este método
    }
    
    // TODO: Implementar triggerGeneric()
    // Throw a RuntimeException with message "Generic runtime error"
    public static void triggerGeneric() {
        throw new RuntimeException("Generic runtime error");
        // TODO: Implementar este método
    }
}
