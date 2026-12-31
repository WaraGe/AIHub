package com.ukbuild.aihub;

import java.util.*;
import java.io.IOException;

class WorkspaceChatTest {
    public static void main(String[] args) throws Exception {
        Map<String,WorkspaceChat.Channel> models = new LinkedHashMap<>();
        models.put("A", q -> "First " + q);
        models.put("B", q -> {
            if (q.contains("First")) throw new AssertionError();
            return "Second";
        });
        models.put("C", q -> { throw new IOException(); });
        WorkspaceChat chat = new WorkspaceChat(models, q -> {
            if (!q.contains("First") || !q.contains("Second")) throw new AssertionError();
            return "Reviewed";
        });
        WorkspaceChat.Turn turn = chat.submit("One");
        if (!"Reviewed".equals(turn.summary) || !turn.failed.equals(Collections.singleton("C")))
            throw new AssertionError();
        if (!chat.submit("Two").answers.get("A").contains("One")) throw new AssertionError();
        turn = new WorkspaceChat(models, q -> "").submit("Three");
        if (!turn.summaryFailed || turn.answers.size() != 2) throw new AssertionError();
        models.clear();
        models.put("D", q -> " ");
        turn = new WorkspaceChat(models, q -> { throw new AssertionError(); }).submit("Four");
        if (!turn.answers.isEmpty() || turn.summary != null) throw new AssertionError();
        System.out.println("WorkspaceChat tests passed");
    }
}
