package bank.exceptions;
//unchecked exception - programming logic error expected
public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(String message) {
        super(message);
    }
}

//if (the balance is less ){
//have the exception called
// }else {
//proceeding logic i js lift from the original method
//}