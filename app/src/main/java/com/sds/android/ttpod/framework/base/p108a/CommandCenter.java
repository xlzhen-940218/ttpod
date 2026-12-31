package com.sds.android.ttpod.framework.base.p108a;

import android.os.Handler;
import android.os.Looper;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.ttpod.framework.base.CommandType;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.ModuleManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.sds.android.ttpod.framework.base.a.b */
/* loaded from: classes.dex */
public final class CommandCenter {

    /* renamed from: a */
    private static CommandCenter instance = new CommandCenter();

    /* renamed from: b */
    private Handler handler = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private Map<Object, Map<CommandID, MethodInvoke>> objectCommandIDMethodInvokeMap = new HashMap();

    /* renamed from: d */
    private Map<ModuleID, Map<CommandID, Set<Object>>> moduleIDMapMap = new EnumMap(ModuleID.class);

    /* renamed from: a */
    public static CommandCenter getInstance() {
        return instance;
    }

    private CommandCenter() {
    }

    /* renamed from: a */
    public void registerReceiver(Object obj, Map<CommandID, Method> map) {
        DebugUtils.assertNotNull(obj, "target");
        DebugUtils.assertDebug();
        if (this.objectCommandIDMethodInvokeMap.containsKey(obj)) {
            throw new IllegalArgumentException("the target Already registered!");
        }
        if (map == null) {
            throw new IllegalArgumentException("the commandMap must not be null!");
        }
        if (!map.isEmpty()) {
            registerMethods(obj, map);
        }
    }

    /* renamed from: b */
    private void registerMethods(Object obj, Map<CommandID, Method> map) {
        EnumMap enumMap = new EnumMap(CommandID.class);
        for (CommandID commandID : map.keySet()) {
            Method method = map.get(commandID);
            enumMap.put(commandID, new MethodInvoke(method, method.getParameterTypes(), method.getReturnType()));
            registerCommandTarget(obj, commandID);
        }
        this.objectCommandIDMethodInvokeMap.put(obj, enumMap);
    }

    /* renamed from: a */
    private void registerCommandTarget(Object obj, CommandID commandID) {
        Map<CommandID, Set<Object>> map = this.moduleIDMapMap.get(commandID.getModuleID());
        EnumMap enumMap = map == null ? new EnumMap(CommandID.class) : (EnumMap) map;
        Set<Object> set = (Set<Object>) enumMap.get(commandID);
        if (set == null) {
            set = new HashSet<>();
        }
        set.add(obj);
        enumMap.put(commandID, set);
        this.moduleIDMapMap.put(commandID.getModuleID(), enumMap);
    }

    /* renamed from: a */
    public void unregisterReceiver(Object obj) {
        DebugUtils.assertNotNull(obj, "target");
        DebugUtils.assertDebug();
        unregisterMethods(obj);
    }

    /* renamed from: b */
    private void unregisterMethods(Object obj) {
        Iterator<Object> it = this.objectCommandIDMethodInvokeMap.keySet().iterator();
        while (it.hasNext()) {
            if (it.next() == obj) {
                it.remove();
                unregisterCommandTargets(obj);
                return;
            }
        }
    }

    /* renamed from: c */
    private void unregisterCommandTargets(Object obj) {
        Iterator<ModuleID> it = this.moduleIDMapMap.keySet().iterator();
        while (it.hasNext()) {
            Map<CommandID, Set<Object>> map = this.moduleIDMapMap.get(it.next());
            Iterator<CommandID> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                Set<Object> set = map.get(it2.next());
                if (set == null) {
                    it2.remove();
                } else {
                    if (set.contains(obj)) {
                        set.remove(obj);
                    }
                    if (set.isEmpty()) {
                        it2.remove();
                    }
                }
            }
            if (map.isEmpty()) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public void execute(Command command) {
        checkCommandAndModuleId(command, null);
        invokeResult(command, (Class) null);
    }

    /* renamed from: a */
    public void postInvokeResult(Command command, ModuleID moduleID) {
        moduleIDNotNull(moduleID);
        checkCommandAndModuleId(command, moduleID);
        invokeResult(command, (Class) null);
    }

    /* renamed from: a */
    public <Result> Result syncExecute(Command command, Class<Result> cls) {
        checkCommandAndModuleId(command, null);
        if (!command.getCommandId().getCommandType().equals(CommandType.TO_MODULE)) {
            throw new IllegalArgumentException("id of Command with result must be CommandType.TO_MODULE");
        }
        return (Result) invokeResult(command, cls);
    }

    /* renamed from: b */
    public void postInvokeResult(Command command) {
        postInvokeResult(command, 0);
    }

    /* renamed from: a */
    public void postInvokeResult(final Command command, int delayMillis) {
        checkCommandAndModuleId(command, null);
        this.handler.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.base.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.this.invokeResult(command, null);
            }
        }, delayMillis);
    }

    /* renamed from: b */
    public void executeOnModule(Command command, ModuleID moduleID) {
        executeDelayed(command, moduleID, 0);
    }

    /* renamed from: a */
    public void executeDelayed(final Command command, ModuleID moduleID, int i) {
        moduleIDNotNull(moduleID);
        checkCommandAndModuleId(command, moduleID);
        this.handler.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.base.a.b.2
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.this.invokeResult(command, null);
            }
        }, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public <Result> Result invokeResult(Command command, Class<Result> cls) {
        DebugUtils.assertDebug();
        CommandID commandId = command.getCommandId();
        ModuleID moduleID = commandId.getModuleID();
        ModuleManager.getInstance().loadCommandById(commandId);
        ModuleManager.getInstance().updateModuleTime(moduleID);
        Map<CommandID, Set<Object>> map = this.moduleIDMapMap.get(moduleID);
        if (map == null || map.isEmpty()) {
            if (EnvironmentUtils.AppConfig.getTestMode() && cls != null) {
                throw new IllegalArgumentException("exeCommand(CommandID." + command.getCommandId().name() + ") with a result must have one target!");
            }
            this.moduleIDMapMap.remove(moduleID);
            return null;
        }
        Set<Object> set = map.get(commandId);
        if (set == null || set.isEmpty()) {
            if (EnvironmentUtils.AppConfig.getTestMode() && cls != null) {
                throw new IllegalArgumentException("exeCommand(CommandID." + command.getCommandId().name() + ") with a result must have one target!");
            }
            map.remove(commandId);
            if (!map.isEmpty()) {
                return null;
            }
            this.moduleIDMapMap.remove(moduleID);
            return null;
        } else if (EnvironmentUtils.AppConfig.getTestMode() && cls != null && set.size() != 1) {
            throw new IllegalArgumentException("exeCommand(CommandID." + command.getCommandId().name() + ") with a result must only have one target!");
        } else {
            Object obj = null;
            for (Object obj2 : set) {
                obj = this.objectCommandIDMethodInvokeMap.get(obj2).get(commandId).invoke(obj2, command, cls);
            }
            return (Result) obj;
        }
    }

    /* renamed from: a */
    private void moduleIDNotNull(ModuleID moduleID) {
        if (moduleID == null) {
            throw new IllegalArgumentException("fromModuleID must not be null!");
        }
    }

    /* renamed from: c */
    private void checkCommandAndModuleId(Command command, ModuleID moduleID) {
        if (command == null) {
            throw new IllegalArgumentException("command can not be null!");
        }
        if (EnvironmentUtils.AppConfig.getTestMode()) {
            if (command.getCommandId().getCommandType().equals(CommandType.FROM_MODULE)) {
                if (moduleID == null) {
                    throw new IllegalArgumentException("Command with CommandType.FROM_MODULE should assign fromModuleID");
                }
                if (!command.getCommandId().getModuleID().equals(moduleID)) {
                    throw new IllegalArgumentException("command(CommandID." + command.getCommandId().name() + ") can not send from module(ModuleID." + moduleID.name() + ")");
                }
            } else if (moduleID != null) {
                throw new IllegalArgumentException("Command with CommandType.TO_MODULE should not assign fromModuleID");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CommandCenter.java */
    /* renamed from: com.sds.android.ttpod.framework.base.a.b$a */
    /* loaded from: classes.dex */
    public static final class MethodInvoke {

        /* renamed from: a */
        private Method method;

        /* renamed from: b */
        private Class[] paramTypes;

        /* renamed from: c */
        private Class returnType;

        private MethodInvoke(Method method, Class[] clsArr, Class cls) {
            this.method = method;
            this.paramTypes = clsArr;
            this.returnType = cls;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public <Result> Result invoke(Object obj, Command command, Class<Result> cls) {
            Result result;
            validateReturnType(command, cls);
            if (EnvironmentUtils.AppConfig.getTestMode() ) {
                try {
                    result = (Result) this.method.invoke(obj, command.getObjects());
                } catch (IllegalArgumentException e) {
                    throw e;
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                } catch (Exception e3) {
                    e3.printStackTrace();
                    result = null;
                }
            } else {
                try {
                    result = (Result) this.method.invoke(obj, command.getObjects());
                } catch (Throwable th) {
                    th.printStackTrace();
                    result = null;
                }
            }
            if (result != null) {
                return result;
            }
            return null;
        }

        /* renamed from: a */
        private <Result> void validateReturnType(Command command, Class<Result> cls) {
            if (EnvironmentUtils.AppConfig.getTestMode()) {
                Object[] m4608b = command.getObjects();
                for (int i = 0; i < m4608b.length; i++) {
                    Class<?> cls2 = m4608b[i] == null ? null : m4608b[i].getClass();
                    if (!isAssignableOrNull(this.paramTypes[i], cls2)) {
                        throw new IllegalArgumentException("Command(CommandID." + command.getCommandId().name() + ") param " + i + " Type not match, " + this.paramTypes[i].getName() + " while expected to be " + cls2.getName());
                    }
                }
                if (cls != null && !isAssignableOrNull(cls, this.returnType)) {
                    throw new IllegalArgumentException("Command(CommandID." + command.getCommandId().name() + ") Return Type not match, " + cls.getName() + " while expected to be " + this.returnType.getName());
                }
            }
        }

        /* renamed from: a */
        private static boolean isAssignableOrNull(Class cls, Class cls2) {
            return cls2 == null || cls.isAssignableFrom(cls2);
        }
    }
}
