package com.sun.jna;

import defpackage.a;
import defpackage.eyfi;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes2.dex */
public interface Library {
    public static final String OPTION_ALLOW_OBJECTS = "allow-objects";
    public static final String OPTION_CALLING_CONVENTION = "calling-convention";
    public static final String OPTION_CLASSLOADER = "classloader";
    public static final String OPTION_FUNCTION_MAPPER = "function-mapper";
    public static final String OPTION_INVOCATION_MAPPER = "invocation-mapper";
    public static final String OPTION_OPEN_FLAGS = "open-flags";
    public static final String OPTION_STRING_ENCODING = "string-encoding";
    public static final String OPTION_STRUCTURE_ALIGNMENT = "structure-alignment";
    public static final String OPTION_SYMBOL_PROVIDER = "symbol-provider";
    public static final String OPTION_TYPE_MAPPER = "type-mapper";

    /* compiled from: PG */
    public static class Handler implements InvocationHandler {
        static final Method OBJECT_EQUALS;
        static final Method OBJECT_HASHCODE;
        static final Method OBJECT_TOSTRING;
        private final Map<Method, FunctionInfo> functions = new WeakHashMap();
        private final Class<?> interfaceClass;
        private final InvocationMapper invocationMapper;
        private final NativeLibrary nativeLibrary;
        private final Map<String, Object> options;

        /* compiled from: PG */
        private static final class FunctionInfo {
            final Function function;
            final InvocationHandler handler;
            final boolean isVarArgs;
            final Object methodHandle;
            final Map<String, ?> options;
            final Class<?>[] parameterTypes;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public FunctionInfo(Object obj) {
                this.handler = null;
                this.function = null;
                this.isVarArgs = false;
                this.options = null;
                this.parameterTypes = null;
                this.methodHandle = obj;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public FunctionInfo(InvocationHandler invocationHandler, Function function, Class<?>[] clsArr, boolean z, Map<String, ?> map) {
                this.handler = invocationHandler;
                this.function = function;
                this.isVarArgs = z;
                this.options = map;
                this.parameterTypes = clsArr;
                this.methodHandle = null;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static {
            try {
                OBJECT_TOSTRING = Object.class.getMethod("toString", null);
                OBJECT_HASHCODE = Object.class.getMethod("hashCode", null);
                OBJECT_EQUALS = Object.class.getMethod("equals", Object.class);
            } catch (Exception unused) {
                throw new Error("Error retrieving Object.toString() method");
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Handler(String str, Class<?> cls, Map<String, ?> map) {
            if (str != null && "".equals(str.trim())) {
                throw new IllegalArgumentException(a.a(str, "Invalid library name \"", "\""));
            }
            if (!cls.isInterface()) {
                throw new IllegalArgumentException(str + " does not implement an interface: " + cls.getName());
            }
            this.interfaceClass = cls;
            HashMap map2 = new HashMap(map);
            this.options = map2;
            int i = true != AltCallingConvention.class.isAssignableFrom(cls) ? 0 : 63;
            if (map2.get(Library.OPTION_CALLING_CONVENTION) == null) {
                map2.put(Library.OPTION_CALLING_CONVENTION, Integer.valueOf(i));
            }
            if (map2.get(Library.OPTION_CLASSLOADER) == null) {
                map2.put(Library.OPTION_CLASSLOADER, cls.getClassLoader());
            }
            this.nativeLibrary = NativeLibrary.getInstance(str, map2);
            this.invocationMapper = (InvocationMapper) map2.get(Library.OPTION_INVOCATION_MAPPER);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Class<?> getInterfaceClass() {
            return this.interfaceClass;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getLibraryName() {
            return this.nativeLibrary.getName();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public NativeLibrary getNativeLibrary() {
            return this.nativeLibrary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01c2  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01d7  */
        @Override // java.lang.reflect.InvocationHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            char c;
            Object obj2;
            Object objInvoke;
            Function function;
            Class<?>[] clsArr;
            HashMap map;
            if (OBJECT_TOSTRING.equals(method)) {
                return "Proxy interface to ".concat(String.valueOf(String.valueOf(this.nativeLibrary)));
            }
            if (OBJECT_HASHCODE.equals(method)) {
                return Integer.valueOf(hashCode());
            }
            if (OBJECT_EQUALS.equals(method)) {
                Object obj3 = objArr[0];
                if (obj3 == null || !Proxy.isProxyClass(obj3.getClass())) {
                    return Boolean.FALSE;
                }
                return Function.valueOf(Proxy.getInvocationHandler(obj3) == this);
            }
            FunctionInfo functionInfo = this.functions.get(method);
            if (functionInfo == null) {
                synchronized (this.functions) {
                    functionInfo = this.functions.get(method);
                    if (functionInfo == null) {
                        Method method2 = eyfi.b;
                        Constructor constructor = null;
                        if (method2 == null) {
                            c = 0;
                            boolean zIsVarArgs = Function.isVarArgs(method);
                            InvocationMapper invocationMapper = this.invocationMapper;
                            InvocationHandler invocationHandler = invocationMapper != null ? invocationMapper.getInvocationHandler(this.nativeLibrary, method) : null;
                            if (invocationHandler == null) {
                                Function function2 = this.nativeLibrary.getFunction(method.getName(), method);
                                Class<?>[] parameterTypes = method.getParameterTypes();
                                HashMap map2 = new HashMap(this.options);
                                map2.put("invoking-method", method);
                                clsArr = parameterTypes;
                                map = map2;
                                function = function2;
                            } else {
                                function = null;
                                clsArr = null;
                                map = null;
                            }
                            functionInfo = new FunctionInfo(invocationHandler, function, clsArr, zIsVarArgs, map);
                            this.functions.put(method, functionInfo);
                        } else {
                            try {
                                if (((Boolean) method2.invoke(method, null)).booleanValue()) {
                                    try {
                                        c = 0;
                                        try {
                                            objInvoke = eyfi.g.invoke(eyfi.e.invoke(null, method.getDeclaringClass(), eyfi.c.invoke(null, null)), method.getDeclaringClass(), method.getName(), eyfi.j.invoke(null, method.getReturnType(), method.getParameterTypes()), method.getDeclaringClass());
                                        } catch (Exception unused) {
                                            if (eyfi.k == null) {
                                                Class clsA = eyfi.a("java.lang.invoke.MethodHandles$Lookup");
                                                Class<?>[] clsArr2 = new Class[1];
                                                clsArr2[c] = Class.class;
                                                if (clsA == null) {
                                                    Logger logger = eyfi.a;
                                                    Level level = Level.FINE;
                                                    String string = Arrays.toString(clsArr2);
                                                    Object[] objArr2 = new Object[2];
                                                    objArr2[c] = null;
                                                    objArr2[1] = string;
                                                    logger.logp(level, "com.sun.jna.internal.ReflectionUtils", "lookupDeclaredConstructor", "Failed to lookup method: <init>#{1}({2})", objArr2);
                                                } else {
                                                    try {
                                                        Constructor declaredConstructor = clsA.getDeclaredConstructor(clsArr2);
                                                        declaredConstructor.setAccessible(true);
                                                        constructor = declaredConstructor;
                                                    } catch (Exception unused2) {
                                                        Logger logger2 = eyfi.a;
                                                        Level level2 = Level.FINE;
                                                        String string2 = Arrays.toString(clsArr2);
                                                        Object[] objArr3 = new Object[2];
                                                        objArr3[c] = clsA;
                                                        objArr3[1] = string2;
                                                        logger2.logp(level2, "com.sun.jna.internal.ReflectionUtils", "lookupDeclaredConstructor", "Failed to lookup method: <init>#{1}({2})", objArr3);
                                                    }
                                                }
                                                eyfi.k = constructor;
                                            }
                                            Constructor constructor2 = eyfi.k;
                                            Object[] objArr4 = new Object[1];
                                            objArr4[c] = method.getDeclaringClass();
                                            Object objNewInstance = constructor2.newInstance(objArr4);
                                            Method method3 = eyfi.d;
                                            Object[] objArr5 = new Object[1];
                                            objArr5[c] = method.getDeclaringClass();
                                            Object objInvoke2 = method3.invoke(objNewInstance, objArr5);
                                            Method method4 = eyfi.f;
                                            Class<?> declaringClass = method.getDeclaringClass();
                                            Object[] objArr6 = new Object[2];
                                            objArr6[c] = method;
                                            objArr6[1] = declaringClass;
                                            objInvoke = method4.invoke(objInvoke2, objArr6);
                                            functionInfo = new FunctionInfo(objInvoke);
                                            this.functions.put(method, functionInfo);
                                            obj2 = functionInfo.methodHandle;
                                            if (obj2 != null) {
                                            }
                                        }
                                    } catch (Exception unused3) {
                                        c = 0;
                                    }
                                    functionInfo = new FunctionInfo(objInvoke);
                                }
                                this.functions.put(method, functionInfo);
                            } catch (IllegalAccessException e) {
                                e = e;
                                throw new RuntimeException(e);
                            } catch (IllegalArgumentException e2) {
                                e = e2;
                                throw new RuntimeException(e);
                            } catch (InvocationTargetException e3) {
                                Throwable cause = e3.getCause();
                                if (cause instanceof RuntimeException) {
                                    throw ((RuntimeException) cause);
                                }
                                if (cause instanceof Error) {
                                    throw ((Error) cause);
                                }
                                throw new RuntimeException(cause);
                            }
                        }
                    } else {
                        c = 0;
                    }
                }
            } else {
                c = 0;
            }
            obj2 = functionInfo.methodHandle;
            if (obj2 != null) {
                Object[] objArrConcatenateVarArgs = functionInfo.isVarArgs ? Function.concatenateVarArgs(objArr) : objArr;
                InvocationHandler invocationHandler2 = functionInfo.handler;
                return invocationHandler2 != null ? invocationHandler2.invoke(obj, method, objArrConcatenateVarArgs) : functionInfo.function.invoke(method, functionInfo.parameterTypes, method.getReturnType(), objArrConcatenateVarArgs, functionInfo.options);
            }
            Method method5 = eyfi.h;
            Object[] objArr7 = new Object[1];
            objArr7[c] = obj;
            Object objInvoke3 = method5.invoke(obj2, objArr7);
            Method method6 = eyfi.i;
            Object[] objArr8 = new Object[1];
            objArr8[c] = objArr;
            return method6.invoke(objInvoke3, objArr8);
        }
    }
}
