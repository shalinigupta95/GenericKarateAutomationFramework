package com.generic.framework.execution;

public final class ExecutionContextManager {

    private static final ThreadLocal<ExecutionContext> CONTEXT =
            ThreadLocal.withInitial(ExecutionContext::new);

    private ExecutionContextManager() {
    }

    public static ExecutionContext getContext() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }

}