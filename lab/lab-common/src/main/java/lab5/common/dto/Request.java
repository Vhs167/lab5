package lab5.common.dto;

public class Request {
    private final String commandName;
    private final HumanBeingRequest humanBeingRequest;
    private final String[] args;

    public Request(String commandName, HumanBeingRequest humanBeingRequest, String[] args){
        this.commandName = commandName;
        this.humanBeingRequest = humanBeingRequest;
        this.args = args;
    }

    public String getCommandName(){
        return commandName;
    }
    public HumanBeingRequest getHumanBeingRequest(){
        return humanBeingRequest;
    }
    public String[] getArgs(){
        return args;
    }
}
