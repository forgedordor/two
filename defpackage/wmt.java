package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wmt extends RuntimeException implements fdjj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wmt(String str, Throwable th) {
        super(str, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjj
    public final /* bridge */ /* synthetic */ Throwable a() {
        String message = getMessage();
        message.getClass();
        return new wmt(message, getCause());
    }
}
