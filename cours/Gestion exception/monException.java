public class monException extends Throwable {
    // mon excpetion avec les cas particuliers
    private String code;
    public monException(String code){
        this.code = code;
    }
    public String getCode() {
        return this.code;
    }
}
