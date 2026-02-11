package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffgx extends ThreadLocal {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        ThreadLocal threadLocal = ffgz.a;
        return new byte[8192];
    }
}
