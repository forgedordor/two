package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vmg implements vdy {
    public final Context a;
    private final fdjx b;
    private final crma c;
    private final srw d;
    private final afzc e;
    private final eksp f;
    private final fdpl g;
    private final Set h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vmg(Context context, fdjx fdjxVar, zqm zqmVar, crma crmaVar, srw srwVar, afzc afzcVar) {
        context.getClass();
        fdjxVar.getClass();
        zqmVar.getClass();
        crmaVar.getClass();
        srwVar.getClass();
        afzcVar.getClass();
        this.a = context;
        this.b = fdjxVar;
        this.c = crmaVar;
        this.d = srwVar;
        this.e = afzcVar;
        this.f = eksp.c("Bugle");
        this.g = new vmf(zqmVar.a(), this);
        this.h = fcwm.d(zqx.b, zqx.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object f(fcxy fcxyVar) {
        if (craf.c || this.c.q()) {
            return true;
        }
        return this.e.f(new agff(crmc.STORAGE_PERMISSIONS), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final Set a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final fdpl b() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, fcxy fcxyVar) throws Throwable {
        vmb vmbVar;
        List list2;
        if (fcxyVar instanceof vmb) {
            vmbVar = (vmb) fcxyVar;
            int i = vmbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                vmbVar.d = i - Integer.MIN_VALUE;
            } else {
                vmbVar = new vmb(this, fcxyVar);
            }
        }
        Object objF = vmbVar.b;
        Object obj = fcyl.a;
        int i2 = vmbVar.d;
        if (i2 == 0) {
            fctl.b(objF);
            vmbVar.a = list;
            vmbVar.d = 1;
            objF = f(vmbVar);
            list2 = list;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = vmbVar.a;
            fctl.b(objF);
            list2 = obj2;
        }
        if (((Boolean) objF).booleanValue()) {
            srv srvVarA = this.d.a("Bugle.Async.ConversationFragment.ActionMode.Callback.onActionItemClicked.Duration");
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                amsv amsvVar = (amsv) ((ajlt) it.next()).g();
                Uri uriE = amsvVar.e();
                String strB = amsvVar.b();
                Uri uriC = amsvVar.c();
                String strG = null;
                amvp amvpVar = amsvVar instanceof amvp ? (amvp) amsvVar : null;
                if (amvpVar != null) {
                    strG = amvpVar.g();
                }
                srvVarA.b(uriE, strB, uriC, strG);
            }
            srvVarA.e(new Void[0]);
        } else {
            this.f.a(Level.WARNING).q("Unable to obtain storage permission. Attachment will not be saved.");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v18, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r10 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
    
        if (r10 != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a0 -> B:34:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, fcxy fcxyVar) throws Throwable {
        vmc vmcVar;
        Iterator it;
        if (fcxyVar instanceof vmc) {
            vmcVar = (vmc) fcxyVar;
            int i = vmcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                vmcVar.e = i - Integer.MIN_VALUE;
            } else {
                vmcVar = new vmc(this, fcxyVar);
            }
        }
        Object objF = vmcVar.c;
        Object obj = fcyl.a;
        int i2 = vmcVar.e;
        if (i2 == 0) {
            fctl.b(objF);
            vmcVar.a = list;
            vmcVar.e = 1;
            objF = f(vmcVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = vmcVar.b;
                it = (Iterator) vmcVar.a;
                fctl.b(objF);
                amsv amsvVar = obj2;
                Uri uri = (Uri) objF;
                if (uri != null) {
                    srv srvVarA = this.d.a("Bugle.Async.ConversationFragment.ActionMode.Callback.onActionItemClicked.Duration");
                    srvVarA.c(amsvVar.e(), uri, amsvVar.b());
                    srvVarA.e(new Void[0]);
                }
                if (it.hasNext()) {
                    amsv amsvVar2 = (amsv) ((ajlt) it.next()).g();
                    vmcVar.a = it;
                    vmcVar.b = amsvVar2;
                    vmcVar.e = 2;
                    amvp amvpVar = amsvVar2 instanceof amvp ? (amvp) amsvVar2 : null;
                    String strG = amvpVar != null ? amvpVar.g() : null;
                    afzc afzcVar = this.e;
                    String strB = amsvVar2.b();
                    strB.getClass();
                    ady adyVar = new ady(strB);
                    if (strG == null) {
                        strG = "";
                    }
                    objF = afzcVar.f(new agau("save_action_plugin", adyVar, strG), vmcVar);
                    amsvVar = amsvVar2;
                }
                return fctx.a;
            }
            list = (List) vmcVar.a;
            fctl.b(objF);
        }
        if (!((Boolean) objF).booleanValue()) {
            this.f.a(Level.WARNING).q("Unable to obtain storage permission. Attachment will not be saved.");
            return fctx.a;
        }
        it = list.iterator();
        if (it.hasNext()) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(List list) {
        auvw.k(this.b, null, null, new vma(list, this, null), 3);
    }
}
