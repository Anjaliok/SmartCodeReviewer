package model;

public class Issue {
    private String type;
    private String message;

    public Issue(String type, String message){
        this.type = type;
        this.message = message;
    }

    public String getType(){
        return type;
    }

    public String getMessage(){
        return message;
    }

    @Override
    public String toString(){
        return type + ":" + message;
    }
}

/*
This class represents a single issue or suggestion detected in the given code.

Each issue has two properties:
- type: defines the category (Error, Warning, Info, Suggestion)
- message: describes the problem or recommendation

The constructor is used to initialize these values when an issue is created.

The toString() method is overridden to provide a readable format of the issue,
which is later used while displaying the analysis report.

This class is part of the model layer and is used to structure the output of the analyzer
in a clean and organized way.
*/
