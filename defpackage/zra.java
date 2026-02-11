package defpackage;

import android.widget.Toast;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zra extends fcyz implements fdat {
    int a;
    final /* synthetic */ zrb b;
    final /* synthetic */ agau c;
    final /* synthetic */ alff d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zra(zrb zrbVar, agau agauVar, alff alffVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zrbVar;
        this.c = agauVar;
        this.d = alffVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zra) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (defpackage.fdxs.c(r5, r4) == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        afzc afzcVar = (afzc) this.b.b.b();
        agau agauVar = this.c;
        this.a = 1;
        obj = afzcVar.f(agauVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((adh) obj).a == -1) {
            zrb zrbVar = this.b;
            Toast.makeText(zrbVar.c, R.string.calendar_event_added, 0).show();
            alff alffVar = this.d;
            if (alffVar.b() != null) {
                eiju eijuVarJ = zrbVar.a.j(alffVar);
                this.a = 2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zra(this.b, this.c, this.d, fcxyVar);
    }
}
