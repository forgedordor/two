package defpackage;

import com.google.android.gms.common.Feature;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcgi extends dcge {
    public final dchz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcgi(dchz dchzVar, defr defrVar) {
        super(4, defrVar);
        this.b = dchzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcgd
    public final boolean a(dchl dchlVar) {
        dcil dcilVar = (dcil) dchlVar.d.get(this.b);
        return dcilVar != null && dcilVar.a.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcgd
    public final Feature[] b(dchl dchlVar) {
        dcil dcilVar = (dcil) dchlVar.d.get(this.b);
        if (dcilVar == null) {
            return null;
        }
        return dcilVar.a.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcge
    public final void c(dchl dchlVar) {
        dcil dcilVar = (dcil) dchlVar.d.remove(this.b);
        if (dcilVar == null) {
            this.a.d(false);
            return;
        }
        ((dcio) dcilVar.b).a.b.a(dchlVar.b, this.a);
        dcilVar.a.a.a();
    }

    @Override // defpackage.dcge, defpackage.dcgj
    public final /* bridge */ /* synthetic */ void g(dchb dchbVar, boolean z) {
    }
}
