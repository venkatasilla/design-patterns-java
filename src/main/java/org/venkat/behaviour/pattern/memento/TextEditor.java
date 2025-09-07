package org.venkat.behaviour.pattern.memento;

public class TextEditor {

private String content;

public void write(String text){
    this.content = text;
}
public String getContent(){
    return content;
}
//save the current state of editor
public EditorMemento save(){
    return new EditorMemento(content);
}
//Restore
public void restore(EditorMemento memento){
    content = memento.getContent();
}





}
