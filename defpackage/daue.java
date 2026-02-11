package defpackage;

import defpackage.daud;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class daue extends fcyz implements fdat {
    int a;
    final /* synthetic */ daud b;
    final /* synthetic */ efwo c;
    final /* synthetic */ ctcj d;
    final /* synthetic */ chnc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public daue(daud daudVar, efwo efwoVar, ctcj ctcjVar, chnc chncVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = daudVar;
        this.c = efwoVar;
        this.d = ctcjVar;
        this.e = chncVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((daue) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c3, code lost:
    
        if (r8 == r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        chna chnaVar;
        chnc chncVar;
        ctcj ctcjVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            daud daudVar = this.b;
            efwo efwoVar = this.c;
            egrv egrvVarGi = ((daud.a) ehlh.a(daudVar.a, daud.a.class, efwoVar)).gi();
            dawh dawhVar = dawk.a;
            this.a = 1;
            obj = dawhVar.a(efwoVar, egrvVarGi, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                chnaVar = (chna) this.b.b.b();
                chncVar = this.e;
                this.a = 3;
                if (chnaVar.b(chncVar, this) != fcylVar) {
                }
                return fcylVar;
            }
            fctl.b(obj);
            if (i != 3) {
                if (i != 4) {
                }
                ctcjVar = this.d;
                if (ctcjVar == ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_NEW_USER || ctcjVar == ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_EXISTING_USER) {
                    ((cdku) this.b.e.b()).c(true);
                }
                return fctx.a;
            }
            if (((Boolean) ((cczi) crbf.bt.get()).e()).booleanValue()) {
                daud daudVar2 = this.b;
                fcsu fcsuVar = daudVar2.c;
                if (((Optional) fcsuVar.b()).isPresent() && daudVar2.d.isPresent() && this.d == ctcj.WELCOME_FLOW_ACCOUNT_SWITCH) {
                    cgte cgteVar = (cgte) ((Optional) fcsuVar.b()).get();
                    efwo efwoVar2 = this.c;
                    this.a = 4;
                    obj = cgteVar.h(efwoVar2, this);
                    if (obj != fcylVar) {
                    }
                    return fcylVar;
                }
            }
            ctcjVar = this.d;
            if (ctcjVar == ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_NEW_USER) {
                ((cdku) this.b.e.b()).c(true);
            }
            return fctx.a;
            if (((Boolean) obj).booleanValue()) {
                cgus cgusVar = (cgus) this.b.d.get();
                this.a = 5;
                obj = cgusVar.g(this);
            }
            ctcjVar = this.d;
            if (ctcjVar == ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_NEW_USER) {
            }
            return fctx.a;
        }
        fctl.b(obj);
        daud daudVar3 = this.b;
        efwo efwoVar3 = this.c;
        ctcj ctcjVar2 = this.d;
        this.a = 2;
        if (daudVar3.c(efwoVar3, ctcjVar2, this) != fcylVar) {
            chnaVar = (chna) this.b.b.b();
            chncVar = this.e;
            this.a = 3;
            if (chnaVar.b(chncVar, this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new daue(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
