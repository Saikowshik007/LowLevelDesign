import java.util.UUID;

public class Compartment{

    private boolean allocated;
    private final Size size;
    private final UUID id;

    private Token token;

    public Compartment(Size size){
        this.size = size;
        this.id = UUID.randomUUID();
        this.allocated = false;
    }


    public boolean isAllocated() {
        return allocated;
    }

    public Size getSize() {
        return size;
    }

    public UUID getId() {
        return id;
    }
    public Token addPackage() {
        if (this.allocated) {
            throw new IllegalStateException("Compartment is already allocated");
        }
        this.allocated = true;
        this.token = new Token();
        return token;
    }

    public Token getToken() {
        return token;
    }

    public void removePackage(UUID code) {
        if (token.isExpired()) {
            throw new IllegalStateException("Token is expired");
        }

        if (!token.getId().equals(code)) {
            throw new IllegalStateException("Provided token is not valid");
        }
        if(this.allocated){
            releasePackage();
        }
    }

    public void  releasePackage() {
        this.allocated = false;
        this.token = null;
    }
    public void markOpen() {
        this.token = null;
    }
}
