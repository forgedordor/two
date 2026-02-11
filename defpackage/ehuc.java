package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehuc implements fbni {
    final /* synthetic */ ehtz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehuc(ehtz ehtzVar) {
        this.a = ehtzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbni
    public final fbnh a(fbrk fbrkVar, fbnc fbncVar, fbnd fbndVar) {
        ehtz ehtzVar = this.a;
        return new ehub(fbndVar.a(fbrkVar, fbncVar.f(esoc.a, ehtzVar.c() + ":" + ehtzVar.b())));
    }
}
