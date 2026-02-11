package com.sun.jna;

import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class CallbackResultContext extends ToNativeContext {
    private Method method;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CallbackResultContext(Method method) {
        this.method = method;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Method getMethod() {
        return this.method;
    }
}
