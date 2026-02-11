package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afpo {
    private static final eksp a = eksp.c("BugleMultiShare");
    private final wob b;
    private final araj c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afpo(wob wobVar, araj arajVar) {
        this.b = wobVar;
        this.c = arajVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4 A[Catch: IllegalStateException -> 0x0038, TryCatch #0 {IllegalStateException -> 0x0038, blocks: (B:12:0x0032, B:33:0x008d, B:35:0x00a4, B:37:0x00ab, B:30:0x007a), top: B:49:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008a -> B:33:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vvw vvwVar, fcxy fcxyVar) throws Throwable {
        afpn afpnVar;
        vvw vvwVar2;
        ArrayList arrayList;
        Iterator it;
        if (fcxyVar instanceof afpn) {
            afpnVar = (afpn) fcxyVar;
            int i = afpnVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                afpnVar.f = i - Integer.MIN_VALUE;
            } else {
                afpnVar = new afpn(this, fcxyVar);
            }
        }
        Object objA = afpnVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = afpnVar.f;
        if (i2 == 0) {
            fctl.b(objA);
            List list = vvwVar.b;
            if (list.isEmpty()) {
                return vvwVar;
            }
            vvwVar2 = vvwVar;
            arrayList = new ArrayList();
            it = list.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = afpnVar.c;
            Object obj2 = afpnVar.b;
            Object obj3 = afpnVar.a;
            vvw vvwVar3 = afpnVar.g;
            try {
                fctl.b(objA);
                arrayList = obj3;
                vvwVar2 = vvwVar3;
                Iterator it2 = obj2;
                vvr vvrVar = (vvr) obj;
                arrayList.add(vvr.b(vvrVar, vvq.a(vvrVar.b, !((eoth) ((aqyq) this.c).a.b()).a("bugle.use_file_processing_pipeline_for_multishare") ? athg.c() : null, (Uri) objA, null, null, 57)));
                it = it2;
                if (it.hasNext()) {
                    obj = (vvs) it.next();
                    if (!(obj instanceof vvr)) {
                        throw new IllegalStateException("Only processed attachments can be copied");
                    }
                    vvr vvrVar2 = (vvr) obj;
                    if (!(vvrVar2.a instanceof dltn)) {
                        throw new IllegalStateException("Only LocalAttachment can be copied");
                    }
                    Uri uri = vvrVar2.b.c;
                    if (uri == null) {
                        throw new IllegalStateException("Processed attachment must have already been copied");
                    }
                    wob wobVar = this.b;
                    afpnVar.g = vvwVar2;
                    afpnVar.a = arrayList;
                    afpnVar.b = it;
                    afpnVar.c = obj;
                    afpnVar.f = 1;
                    objA = wobVar.a(uri, afpnVar);
                    it2 = it;
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    vvr vvrVar3 = (vvr) obj;
                    arrayList.add(vvr.b(vvrVar3, vvq.a(vvrVar3.b, !((eoth) ((aqyq) this.c).a.b()).a("bugle.use_file_processing_pipeline_for_multishare") ? athg.c() : null, (Uri) objA, null, null, 57)));
                    it = it2;
                    if (it.hasNext()) {
                        return vvw.c(vvwVar2, null, arrayList, null, false, null, null, false, 0, null, 2045);
                    }
                }
            } catch (IllegalStateException e) {
                ((eksl) ((eksl) a.j()).g(e)).q("Failed to copy draft in multi share.");
                return null;
            }
        }
    }
}
