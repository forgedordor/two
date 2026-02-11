package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjzp implements cmit {
    final /* synthetic */ fcsu a;
    final /* synthetic */ fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjzp(fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmit
    public final Optional a() {
        ckbx ckbxVar = (ckbx) ckce.a.createBuilder();
        ckbxVar.getClass();
        ckbz ckbzVar = ((chvg) this.a.b()).d() ? ckbz.TOGGLE_STATE_ENABLED : ckbz.TOGGLE_STATE_USER_DISABLED;
        ckbzVar.getClass();
        ckbxVar.copyOnWrite();
        ckce ckceVar = (ckce) ckbxVar.instance;
        ckceVar.e = ckbzVar.e;
        ckceVar.b |= 2;
        evsn evsnVarBuild = ckbxVar.build();
        evsnVarBuild.getClass();
        return Optional.of((ckce) evsnVarBuild);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmis
    public final void c() {
        ((ains) this.b.b()).c("Bugle.Rcs.Settings.Data.Migration.Counts");
    }

    @Override // defpackage.cmit
    public final void b() {
    }
}
