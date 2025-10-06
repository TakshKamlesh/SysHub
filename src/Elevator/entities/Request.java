package Elevator.entities;

public class Request {

    private ExternalRequest externalRequest;
    private InternalRequest internalRequest;
    private User user;

    public Request(ExternalRequest externalRequest, InternalRequest internalRequest){
        this.externalRequest = externalRequest;
        this.internalRequest = internalRequest;
    }

    public ExternalRequest getExternalRequest() {
        return externalRequest;
    }

    public InternalRequest getInternalRequest() {
        return internalRequest;
    }
}
