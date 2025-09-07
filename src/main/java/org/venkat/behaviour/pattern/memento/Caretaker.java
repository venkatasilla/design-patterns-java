package org.venkat.behaviour.pattern.memento;

import java.util.Stack;

/**
 * History Class: Manage mementos(Snapshot of the Text Editor state)
 */
public class Caretaker {
    private final Stack<EditorMemento> history = new Stack<>();

    public void saveState(TextEditor textEditor){
        history.push(textEditor.save());
    }

    public void undo(TextEditor textEditor){
        if(!history.empty()){
            history.pop();
            textEditor.restore(history.peek());
        }
    }
}
