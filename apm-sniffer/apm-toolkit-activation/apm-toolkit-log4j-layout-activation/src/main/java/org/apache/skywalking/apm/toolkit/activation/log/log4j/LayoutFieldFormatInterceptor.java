package org.apache.skywalking.apm.toolkit.activation.log.log4j;
import org.apache.skywalking.apm.agent.core.plugin.interceptor.enhance.EnhancedInstance;
import org.apache.skywalking.apm.agent.core.plugin.interceptor.enhance.InstanceMethodsAroundInterceptor;
import org.apache.skywalking.apm.agent.core.plugin.interceptor.enhance.MethodInterceptResult;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class LayoutFieldFormatInterceptor implements InstanceMethodsAroundInterceptor {
    private static final String TRACE_ID_KEY = "tid";
    private static final String TARGET_FIELD_NAME = "traceId";
    private static volatile Field nameField;

    @Override
    public void beforeMethod(EnhancedInstance objInst, Method method, Object[] allArguments,
                             Class<?>[] argumentsTypes, MethodInterceptResult result) {
       /*
         if (!isTraceIdField(objInst)) {
            return;
        }
        if (allArguments == null || allArguments.length == 0 || !(allArguments[0] instanceof LogEvent)) {
            return;
        }
        LogEvent logEvent = (LogEvent) allArguments[0];

        String globalTraceId = ContextManager.getGlobalTraceId();
        if (globalTraceId == null || globalTraceId.isEmpty()) {
            return;
        }

        ReadOnlyStringMap contextData = logEvent.getContextData();
        if (contextData.containsKey(TRACE_ID_KEY)) {
            return;
        }
        try {
            ThreadContext.put(TRACE_ID_KEY, globalTraceId);
          } catch (Exception e) { }
        */
    }

    private boolean isTraceIdField(EnhancedInstance objInst) {
        try {
            if (nameField == null) {
                synchronized (this.getClass()) {
                    if (nameField == null) {
                        nameField = objInst.getClass().getDeclaredField("name");
                        nameField.setAccessible(true);
                    }
                }
            }
            String fieldName = (String) nameField.get(objInst);
            return TARGET_FIELD_NAME.equals(fieldName);
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Object afterMethod(EnhancedInstance objInst, Method method, Object[] allArguments, Class<?>[] argumentsTypes, Object ret) {
        return ret;
    }

    @Override
    public void handleMethodException(EnhancedInstance objInst, Method method, Object[] allArguments, Class<?>[] argumentsTypes, Throwable t) {
    }
}
