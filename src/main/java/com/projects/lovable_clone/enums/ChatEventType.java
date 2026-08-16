package com.projects.lovable_clone.enums;

public enum ChatEventType {
    THOUGHT, //Thought for 2s
    MESSAGE, // Standard Conversational texts
    FILE_EDIT, // code generation <file>
    TOOL_LOG // "Reading file" <tool>
}
