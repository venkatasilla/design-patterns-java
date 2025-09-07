package org.venkat.behaviour.pattern.memento;

public class TextEditorMain {

    public static void main(String[] argrs){
        TextEditor editor = new TextEditor();
        Caretaker history = new Caretaker();
        editor.write("A");
        history.saveState(editor);
        editor.write("B");
        history.saveState(editor);

        editor.write("C");
        history.saveState(editor);
        //removes the latest content
        history.undo(editor);

        System.out.println(editor.getContent());
    }
}
