package defpackage;

import android.app.Activity;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dplc implements dpkv {
    private static final ekrg f = ekrg.c("com/google/android/libraries/compose/ui/keyboard/persistence/KeyboardDataPersistenceProtoDataStore");
    public final diep a;
    public final ecjh b;
    public final fdjx c;
    public final dngc d;
    public volatile dple e;
    private final Activity g;
    private fdlr h;
    private int i;
    private dpjd j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dplc(Activity activity, diep diepVar, ecjh ecjhVar, fdjx fdjxVar, dngc dngcVar) {
        activity.getClass();
        diepVar.getClass();
        ecjhVar.getClass();
        fdjxVar.getClass();
        dngcVar.getClass();
        this.g = activity;
        this.a = diepVar;
        this.b = ecjhVar;
        this.c = fdjxVar;
        this.d = dngcVar;
        this.j = dpjd.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c(dpjd dpjdVar, int i) {
        Integer numValueOf;
        if (dpjdVar != dpjd.a || i < 0) {
            return;
        }
        Activity activity = this.g;
        if (dpgx.f(activity)) {
            dple dpleVar = this.e;
            numValueOf = dpleVar != null ? Integer.valueOf(dpleVar.c) : null;
        } else {
            dple dpleVar2 = this.e;
            if (dpleVar2 != null) {
                numValueOf = Integer.valueOf(dpleVar2.d);
            }
        }
        if (numValueOf != null && i == numValueOf.intValue()) {
            return;
        }
        this.e = null;
        boolean zF = dpgx.f(activity);
        ((ekrd) f.h().h("com/google/android/libraries/compose/ui/keyboard/persistence/KeyboardDataPersistenceProtoDataStore", "saveHeightToDataStore", 89, "KeyboardDataPersistenceProtoDataStore.kt")).x("Saving keyboard height of %d (is portrait: %s)", i, zF);
        fdlr fdlrVar = this.h;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        this.h = fdil.d(this.c, null, null, new dpkz(this, zF, i, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpje
    public final void a(int i) {
        this.i = i;
        c(this.j, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpje
    public final void b(dpjd dpjdVar) {
        dpjdVar.getClass();
        this.j = dpjdVar;
        c(dpjdVar, this.i);
    }
}
