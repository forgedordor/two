package defpackage;

import com.google.android.apps.messaging.shared.conversation.draft.EditingData;
import j$.time.Instant;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vxq extends fcyz implements fdau {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    final /* synthetic */ vzk c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vxq(vzk vzkVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = vzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        vxq vxqVar = new vxq(this.c, (fcxy) obj3);
        vxqVar.a = (vxg) obj;
        vxqVar.b = (vvw) obj2;
        return vxqVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, vxg] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        boolean z2;
        fctl.b(obj);
        ?? r10 = this.a;
        Object obj2 = this.b;
        vzz vzzVarB = r10.b();
        vvw vvwVar = (vvw) obj2;
        Instant instant = vvwVar.g;
        fcsu fcsuVar = this.c.f;
        boolean z3 = true;
        boolean z4 = false;
        boolean z5 = ((Boolean) fcsuVar.b()).booleanValue() && vvwVar.f != null;
        List list = vvwVar.b;
        if (list.isEmpty()) {
            z = true;
            z3 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((vvs) it.next()) instanceof vvp) {
                    z = true;
                    break;
                }
            }
            z = true;
            z3 = false;
        }
        if (((Boolean) fcsuVar.b()).booleanValue()) {
            EditingData editingData = vvwVar.f;
            if (!fdgn.j(editingData != null ? editingData.b : null, vvwVar.a, false)) {
                z2 = false;
                z4 = z;
            }
        } else {
            z2 = false;
        }
        boolean zB = vvwVar.b();
        waa waaVarC = r10.c();
        boolean z6 = waaVarC != null ? waaVarC.c : z2;
        if (instant != null) {
            z2 = z;
        }
        return new vzm(vzzVarB, z2, z5, z3, z4, zB, z6);
    }
}
