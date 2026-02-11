package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ason implements egyi {
    public final String a;
    final /* synthetic */ asoq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ason(asoq asoqVar, String str) {
        this.b = asoqVar;
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final eopy a() {
        asoq asoqVar = this.b;
        return new eopy(auvw.c(asoqVar.c, fcyi.a, fdjz.a, new asom(asoqVar, this, null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final ListenableFuture b() {
        asoq asoqVar = this.b;
        return auvw.c(asoqVar.c, fcyi.a, fdjz.a, new asok(this, asoqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final /* bridge */ /* synthetic */ Object c() {
        return asoq.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, fcxy fcxyVar) {
        asol asolVar;
        boolean zE;
        if (fcxyVar instanceof asol) {
            asolVar = (asol) fcxyVar;
            int i = asolVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asolVar.c = i - Integer.MIN_VALUE;
            } else {
                asolVar = new asol(this, fcxyVar);
            }
        }
        Object objC = asolVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = asolVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (fdgn.H(str)) {
                ((eksl) asoq.b.h()).q("bot id is empty, skipping capabilities");
                zE = false;
                ((eksl) asoq.b.h()).t("supportsChatbotCapabilities: %s", Boolean.valueOf(zE));
                if (zE) {
                    aspz aspzVar = (aspz) this.b.k.b();
                    enew enewVar = (enew) enfa.a.createBuilder();
                    enewVar.getClass();
                    enwn.d(8, enewVar);
                    aspzVar.d(enwn.a(enewVar), str);
                } else {
                    aspz aspzVar2 = (aspz) this.b.k.b();
                    enew enewVar2 = (enew) enfa.a.createBuilder();
                    enewVar2.getClass();
                    enwn.d(7, enewVar2);
                    aspzVar2.d(enwn.a(enewVar2), str);
                }
                return Boolean.valueOf(zE);
            }
            asoq asoqVar = this.b;
            aspz aspzVar3 = (aspz) asoqVar.k.b();
            enew enewVar3 = (enew) enfa.a.createBuilder();
            enewVar3.getClass();
            enwn.d(6, enewVar3);
            aspzVar3.d(enwn.a(enewVar3), str);
            ((eksl) asoq.b.h()).t("start bot capabilities exchange for bot: '%s'", str);
            eiju eijuVarD = asoqVar.l.d(((asqx) asoqVar.h.b()).b(str));
            asolVar.d = str;
            asolVar.c = 1;
            objC = fdxs.c(eijuVarD, asolVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = asolVar.d;
            fctl.b(objC);
        }
        assi assiVar = (assi) objC;
        ((eksl) asoq.b.h()).t("capabilities: %s", assiVar);
        zE = assiVar.e("urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.chatbot");
        ((eksl) asoq.b.h()).t("supportsChatbotCapabilities: %s", Boolean.valueOf(zE));
        if (zE) {
        }
        return Boolean.valueOf(zE);
    }
}
