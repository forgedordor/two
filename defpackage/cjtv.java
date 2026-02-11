package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public class cjtv implements egps<evwl<cjtu>, Void> {
    final /* synthetic */ cqce a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjtv(cqce cqceVar) {
        this.a = cqceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egps
    public final /* bridge */ /* synthetic */ void c(Object obj, Object obj2) {
        this.a.m("Successfully stored PhoneNumberRecord");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egps
    public final /* bridge */ /* synthetic */ void f(Object obj, Throwable th) {
        this.a.r(String.format("Error while trying to store PhoneNumberRecord, Failure: %s", th.getMessage()));
    }

    @Override // defpackage.egps
    public final /* synthetic */ void b(Object obj) {
    }
}
