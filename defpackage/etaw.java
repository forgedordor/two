package defpackage;

import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class etaw extends etay {
    final /* synthetic */ Method a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etaw(Method method) {
        this.a = method;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.etay
    public final Object a(Class cls) {
        etay.b(cls);
        return this.a.invoke(null, cls, Object.class);
    }
}
