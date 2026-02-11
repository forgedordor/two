package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hyh implements hnx {
    final /* synthetic */ hyi a;
    final /* synthetic */ Object b;
    final /* synthetic */ hyq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hyh(hyi hyiVar, Object obj, hyq hyqVar) {
        this.a = hyiVar;
        this.b = obj;
        this.c = hyqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnx
    public final void a() {
        hyi hyiVar = this.a;
        cuz cuzVar = hyiVar.c;
        Object obj = this.b;
        Object objB = cuzVar.b(obj);
        hyq hyqVar = this.c;
        if (objB == hyqVar) {
            hyiVar.a(hyqVar, hyiVar.b, obj);
        }
    }
}
