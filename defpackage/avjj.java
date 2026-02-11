package defpackage;

import android.provider.ContactsContract;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avjj implements avjf {
    public static final eksp a = eksp.c("BugleContacts");
    public final egsh b;
    public final fcsu c;
    public final fcsu d;
    private final fdjx e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avjj(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, egsh egshVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        egshVar.getClass();
        fcsuVar6.getClass();
        fcsuVar8.getClass();
        this.e = fdjxVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fcsuVar4;
        this.b = egshVar;
        this.c = fcsuVar6;
        this.j = fcsuVar7;
        this.d = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        avjg avjgVar;
        eieu eieuVarH;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof avjg) {
            avjgVar = (avjg) fcxyVar;
            int i = avjgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avjgVar.c = i - Integer.MIN_VALUE;
            } else {
                avjgVar = new avjg(this, fcxyVar);
            }
        }
        Object obj = avjgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avjgVar.c;
        if (i2 != 0) {
            if (i2 == 1) {
                eieu eieuVar2 = avjgVar.d;
                try {
                    fctl.b(obj);
                    eieuVarH = eieuVar2;
                } catch (Throwable th2) {
                    th = th2;
                    eieuVar = eieuVar2;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = avjgVar.d;
                try {
                    fctl.b(obj);
                    fczl.a(eieuVar, null);
                    return fctx.a;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            try {
                throw th;
            } catch (Throwable th4) {
                fczl.a(eieuVar, th);
                throw th4;
            }
        }
        fctl.b(obj);
        eieuVarH = eiiy.h("ContactsSync#forceSync");
        try {
            avii aviiVar = (avii) this.h.b();
            avjgVar.d = eieuVarH;
            avjgVar.c = 1;
            if (aviiVar.a(4, avjgVar) != fcylVar) {
            }
            return fcylVar;
        } catch (Throwable th5) {
            eieuVar = eieuVarH;
            th = th5;
        }
        avjo avjoVar = (avjo) this.i.b();
        avjgVar.d = eieuVarH;
        avjgVar.c = 2;
        if (avjoVar.a(4, avjgVar) != fcylVar) {
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avjf
    public final void b() {
        if (((avbt) this.j.b()).a()) {
            ((eksl) a.h()).q("Registering contacts observers");
            avih avihVar = (avih) this.f.b();
            ((egxv) avihVar.b.b()).d(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, false, avihVar);
            avjn avjnVar = (avjn) this.g.b();
            ((egxv) avjnVar.b.b()).d(ContactsContract.DeletedContacts.CONTENT_URI, false, avjnVar);
            auvw.k(this.e, null, null, new avjh(this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avjf
    public final void c() {
        ((eksl) a.h()).q("Unregistering contacts observers");
        ((avih) this.f.b()).b();
        ((avjn) this.g.b()).b();
        auvw.k(this.e, null, null, new avji(this, null), 3);
    }
}
