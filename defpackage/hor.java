package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hor implements fdap {
    final /* synthetic */ fdap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hor(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return this.a.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
    }
}
