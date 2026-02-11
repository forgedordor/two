package defpackage;

import j$.time.Instant;
import java.io.Closeable;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wyu extends fcyz implements fdat {
    int a;
    final /* synthetic */ wyy b;
    Object c;
    final /* synthetic */ wyj d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wyu(fcxy fcxyVar, wyj wyjVar, wyy wyyVar) {
        super(2, fcxyVar);
        this.d = wyjVar;
        this.b = wyyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wyu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:7:0x0014, B:28:0x00ab, B:30:0x00b8, B:31:0x00c4, B:10:0x001d, B:25:0x008e, B:13:0x0026, B:18:0x003b, B:20:0x005f, B:23:0x0077), top: B:39:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:7:0x0014, B:28:0x00ab, B:30:0x00b8, B:31:0x00c4, B:10:0x001d, B:25:0x008e, B:13:0x0026, B:18:0x003b, B:20:0x005f, B:23:0x0077), top: B:39:0x0008 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, java.io.Closeable] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Closeable closeableH;
        Object objC;
        Object obj2;
        List list;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.a;
        try {
            if (r1 == 0) {
                fctl.b(obj);
                closeableH = eiiy.h("MapiMessageSender#send");
                ekrw ekrwVarH = wyy.a.h();
                ekrwVarH.X(eksq.a, "BugleComposeRow2");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/MapiMessageSender$send$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 237, "MapiMessageSender.kt");
                wyj wyjVar = this.d;
                ekrdVar.t("Compose row sending %s", wyjVar);
                Instant instant = wyjVar.b;
                if (instant != null) {
                    eiju eijuVarA = this.b.d.a(wyjVar.a, instant);
                    eijuVarA.getClass();
                    this.e = closeableH;
                    this.a = 1;
                    if (fdxs.c(eijuVarA, this) == fcylVar) {
                    }
                } else {
                    eiju eijuVarB = this.b.d.b(wyjVar.a);
                    eijuVarB.getClass();
                    this.e = closeableH;
                    this.a = 2;
                    if (fdxs.c(eijuVarB, this) != fcylVar) {
                        wyi wyiVar = this.d.c;
                        cmfo cmfoVar = (cmfo) this.b.i.b();
                        this.e = closeableH;
                        this.c = wyiVar;
                        this.a = 3;
                        objC = cmfoVar.c(this);
                        if (objC != fcylVar) {
                        }
                    }
                }
                return fcylVar;
            }
            if (r1 == 1) {
                closeableH = (Closeable) this.e;
                fctl.b(obj);
            } else {
                if (r1 == 2) {
                    closeableH = (Closeable) this.e;
                    fctl.b(obj);
                    wyi wyiVar2 = this.d.c;
                    cmfo cmfoVar2 = (cmfo) this.b.i.b();
                    this.e = closeableH;
                    this.c = wyiVar2;
                    this.a = 3;
                    objC = cmfoVar2.c(this);
                    if (objC != fcylVar) {
                        obj2 = wyiVar2;
                        obj = objC;
                        vup vupVarA = vuo.a((cqsz) obj);
                        list = ((wyi) obj2).b;
                        if (list == null) {
                        }
                    }
                    return fcylVar;
                }
                obj2 = this.c;
                closeableH = (Closeable) this.e;
                fctl.b(obj);
                vup vupVarA2 = vuo.a((cqsz) obj);
                list = ((wyi) obj2).b;
                if (list == null) {
                    this.b.h.f(((wyi) obj2).a, list, vupVarA2);
                } else {
                    this.b.h.g(((wyi) obj2).a, ((wyi) obj2).c, vupVarA2);
                }
            }
            fczl.a(closeableH, null);
            return fctx.a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(r1, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wyu wyuVar = new wyu(fcxyVar, this.d, this.b);
        wyuVar.e = obj;
        return wyuVar;
    }
}
